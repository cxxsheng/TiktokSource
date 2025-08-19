package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O13, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O13 extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public final View d;
    public final View e;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        View mView = this.d;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        return mView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O13(Context mContext) throws Throwable {
        super(mContext, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mContext), R.layout.__res_0x7f0d25bc, this, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pw3);
        this.b = C2287831Ea2.LIZLLL;
    }

    @Override // X.AbstractC2287641EZj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pla14.v.vie.PlaybackLoadMoreFooter", "com_ss_android_ugc_aweme_mix_playback_view_viewholder_PlaybackLoadMoreFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILLIIL(refreshLayout, oldState, newState);
        int i = C0O14.LIZ[newState.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                this.e.setVisibility(0);
                return;
            }
            return;
        }
        this.e.setVisibility(8);
    }
}
