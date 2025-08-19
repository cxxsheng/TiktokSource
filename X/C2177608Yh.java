package X;

import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2177608Yh extends BaseDitoView<C16P8> {
    public final InterfaceC1916910zsE v;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        super.onCreate();
        setVisibility(8);
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = this.v.r0();
        goodsDetailBizContainerFragmentR0.z4().g.observe(goodsDetailBizContainerFragmentR0, new AObserverS238S0100000_4(this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d23, this, true);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsNativeDetailPayFooterView", "com_bytedance_locallife_pdp_view_NewGoodsNativeDetailPayFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2177608Yh(Context context, InterfaceC1916910zsE bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        this.v = bizContext;
    }
}
