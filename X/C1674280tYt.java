package X;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674280tYt extends C1677040tdL {
    public boolean B;

    @Override // X.C1677040tdL
    public final void LJIILLIIL() {
    }

    @Override // X.C1677040tdL
    public int getContainerType() {
        return 0;
    }

    public final IHunterView.LoadType getHunterLoadType() {
        HunterContainerView mHunterContainerView = getMHunterContainerView();
        if (mHunterContainerView != null) {
            return mHunterContainerView.getLoadType();
        }
        return null;
    }

    @Override // X.C1677040tdL, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZJ(String str) {
        super.LIZJ(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1674280tYt(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setGrayState(Aweme aweme) {
        boolean z;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
            z = feedCardTemplateInfo.isGray;
        } else {
            z = false;
        }
        if (z == this.B) {
            return;
        }
        if (z) {
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            setLayerType(2, paint);
            this.B = true;
            return;
        }
        setLayerType(0, null);
        this.B = false;
    }

    @Override // X.C1677040tdL, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.ali9.AlienCardContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_aliencard_AlienCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1677040tdL, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LIZ(InterfaceC1659530tB6 feedContext, Aweme aweme, InterfaceC1653600t1X interfaceC1653600t1X, IBulletHolderProviderFactory iBulletHolderProviderFactory, VideoItemParams params, View view) {
        AbstractC1674240tYp abstractC1674240tYp;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(params, "params");
        if ((interfaceC1653600t1X instanceof AbstractC1674240tYp) && (abstractC1674240tYp = (AbstractC1674240tYp) interfaceC1653600t1X) != null) {
            abstractC1674240tYp.d = this;
        }
        setGrayState(aweme);
        super.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactory, params, null);
    }
}
