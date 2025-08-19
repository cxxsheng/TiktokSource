package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616780O0z extends AbstractC2287641EZj implements InterfaceC564930Lyy {
    public ProgressBar d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.wid.RefreshHeaderView", "com_ss_android_ugc_aweme_listen_widgets_RefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C616780O0z(Context context) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21c2, this), R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        ViewGroup.LayoutParams layoutParams = progressBar.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = StatusBarUtil.getStatusBarHeight() / 2;
        }
        this.b = C2287831Ea2.LIZLLL;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = C0O10.LIZ[newState.ordinal()];
        ProgressBar progressBar = null;
        if (i != 1) {
            if (i == 2) {
                ProgressBar progressBar2 = this.d;
                if (progressBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBar = progressBar2;
                }
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        ProgressBar progressBar3 = this.d;
        if (progressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            progressBar = progressBar3;
        }
        progressBar.setVisibility(0);
    }
}
