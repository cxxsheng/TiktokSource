package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677200tdb extends BulletHolderContainerView {
    public final String x;
    public BulletContainerView y;

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public BulletContainerView getBulletView() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILL() {
        super.LJIILL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" call unbind");
        ALog.i(this.x, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1677200tdb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = "UgBulletHolderContainerView_TAG";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletHolderProviderFactory mFactory = getMFactory();
        if (mFactory != null) {
            mFactory.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZJ(String str) {
        if (str != null && str.length() != 0) {
            if (this.y == null) {
                ALog.i(this.x, "bullet view is null");
                ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
                if (iLuckyDogServiceProviderLJIILJJIL != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLuckyDogServiceProviderLJIILJJIL.LJIIL(context, new ALambdaS158S1100000_33(this, str, 1));
                    return;
                }
                return;
            }
            LJIILLIIL(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.ugbulletholder.UgBulletHolderContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_ugbulletholder_UgBulletHolderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILLIIL(String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current view is ");
        sb.append(hashCode());
        sb.append(" start load uri, scheme is ");
        sb.append(str);
        sb.append(", current hash is ");
        sb.append(hashCode());
        sb.append("， the bullet view is ");
        BulletContainerView bulletContainerView = this.y;
        if (bulletContainerView != null) {
            numValueOf = Integer.valueOf(bulletContainerView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i(this.x, StringBuilderCache.release(sb));
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            BulletContainerView bulletContainerView2 = this.y;
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, getTemplate());
            iLuckyDogServiceProviderLJIILJJIL.LIZ(bulletContainerView2, str, contextProviderFactory, getLifeCycle());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZLLL(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.LIZLLL(uri, e);
    }
}
