package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457110nuc extends FrameLayout {
    public final Lazy a;
    public final Lazy b;

    private final FrameLayout getNormalMessageLayout() {
        return (FrameLayout) this.a.getValue();
    }

    private final FrameLayout getSpecialMessageLayout() {
        return (FrameLayout) this.b.getValue();
    }

    public final FrameLayout getNormalLayout() {
        FrameLayout normalMessageLayout = getNormalMessageLayout();
        Intrinsics.checkNotNullExpressionValue(normalMessageLayout, "<get-normalMessageLayout>(...)");
        return normalMessageLayout;
    }

    public final FrameLayout getSpecialLayout() {
        FrameLayout specialMessageLayout = getSpecialMessageLayout();
        Intrinsics.checkNotNullExpressionValue(specialMessageLayout, "<get-specialMessageLayout>(...)");
        return specialMessageLayout;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.v.MessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_view_MessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1457110nuc(FragmentActivity context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 68));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c0d, this, true);
        if (FloatWindowSetting.LJ().LIZIZ()) {
            setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08618f));
        }
    }
}
