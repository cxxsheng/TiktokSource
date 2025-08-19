package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458900nxV extends FloatWindow {
    public final C1458330nwa g;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final View LIZLLL() {
        return this.g;
    }

    public final TextView LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._2bf_res_0x7f0ab844);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nwa] */
    public C1458900nxV(FragmentActivity context, ViewGravity gravity) {
        super(context, gravity);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.g = new ConstraintLayout(context, gravity) { // from class: X.0nwa
            public final Lazy a;
            public final Lazy b;

            private final ImageView getBackgroundView() {
                return (ImageView) this.a.getValue();
            }

            private final ImageView getGameFloatBallView() {
                return (ImageView) this.b.getValue();
            }

            @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.v.BallView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_view_BallView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(gravity, "gravity");
                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 59));
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 60));
                int i = C1458360nwd.LIZ[gravity.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfb, this, true);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfa, this, true);
                }
                if (FloatWindowSetting.LJFF()) {
                    getBackgroundView().setImageResource(R.drawable.__res_0x7f086206);
                    getGameFloatBallView().setAlpha(0.4f);
                } else {
                    getBackgroundView().setImageResource(R.drawable.__res_0x7f086205);
                    getGameFloatBallView().setAlpha(0.5f);
                }
            }
        };
    }
}
