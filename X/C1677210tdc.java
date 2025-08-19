package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677210tdc extends BulletHolderContainerView {
    public boolean A;
    public BulletContainerView x;
    public String y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public BulletContainerView getBulletView() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILL() {
        super.LJIILL();
        ALog.i(this.z, "unBind is called");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1677210tdc(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = "UgLoadOneBulletHolderContainerView";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ALog.i(this.z, "onBulletLoadUriSuccess is called");
        this.A = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.ugloadonebulletholder.UgLoadOneBulletHolderContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_ugloadonebulletholder_UgLoadOneBulletHolderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZJ(String str) {
        String str2 = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl is called, schema is ");
        sb.append(str);
        ALog.i(str2, StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (!Intrinsics.areEqual(str, this.y)) {
                this.A = false;
            }
            this.y = str;
            if (this.x == null) {
                ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
                if (iLuckyDogServiceProviderLJIILJJIL != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLuckyDogServiceProviderLJIILJJIL.LJIIL(context, new ALambdaS917S0100000_33(this, 248));
                    return;
                }
                return;
            }
            if (!this.A) {
                LJIILLIIL(str);
            }
            this.y = str;
        }
    }

    public final void LJIILLIIL(String str) {
        Integer numValueOf;
        String str2 = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current view is ");
        sb.append(hashCode());
        sb.append(" start load uri, scheme is ");
        sb.append(str);
        sb.append(", current hash is ");
        sb.append(hashCode());
        sb.append("， the bullet view is ");
        BulletContainerView bulletContainerView = this.x;
        if (bulletContainerView != null) {
            numValueOf = Integer.valueOf(bulletContainerView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i(str2, StringBuilderCache.release(sb));
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            BulletContainerView bulletContainerView2 = this.x;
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
        ALog.i(this.z, "onBulletLoadFail is called");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZ(InterfaceC1659530tB6 feedContext, Aweme aweme, InterfaceC1653600t1X interfaceC1653600t1X, IBulletHolderProviderFactory iBulletHolderProviderFactory, VideoItemParams params, View view) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactory, params, null);
    }
}
