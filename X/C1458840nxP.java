package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458840nxP extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    private final ImageView getAudienceCountImvView() {
        return (ImageView) this.f.getValue();
    }

    private final TextView getAudienceCountView() {
        return (TextView) this.d.getValue();
    }

    private final ImageView getBackgroundView() {
        return (ImageView) this.b.getValue();
    }

    private final ConstraintLayout getContentView() {
        return (ConstraintLayout) this.c.getValue();
    }

    private final ImageView getDiggCountImvView() {
        return (ImageView) this.g.getValue();
    }

    private final TextView getDiggCountView() {
        return (TextView) this.e.getValue();
    }

    private final ConstraintLayout getRootView() {
        return (ConstraintLayout) this.a.getValue();
    }

    public final TextView D1() {
        TextView audienceCountView = getAudienceCountView();
        Intrinsics.checkNotNullExpressionValue(audienceCountView, "<get-audienceCountView>(...)");
        return audienceCountView;
    }

    public final View E1() {
        ImageView backgroundView = getBackgroundView();
        Intrinsics.checkNotNullExpressionValue(backgroundView, "<get-backgroundView>(...)");
        return backgroundView;
    }

    public final View H1() {
        ConstraintLayout contentView = getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "<get-contentView>(...)");
        return contentView;
    }

    public final TextView I1() {
        TextView diggCountView = getDiggCountView();
        Intrinsics.checkNotNullExpressionValue(diggCountView, "<get-diggCountView>(...)");
        return diggCountView;
    }

    public final View P1() {
        ConstraintLayout rootView = getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "<get-rootView>(...)");
        return rootView;
    }

    public final ArrayList<View> L1() {
        return CollectionsKt__CollectionsKt.arrayListOf(getAudienceCountImvView(), getAudienceCountView(), getDiggCountImvView(), getDiggCountView());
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.v.RoomStateView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_view_RoomStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458840nxP(FragmentActivity context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 76));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 72));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 73));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 71));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 75));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 70));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 74));
        if (FloatWindowSetting.LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c10, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c0f, this, true);
        }
        getAudienceCountView().setTypeface(Typeface.DEFAULT_BOLD);
        getDiggCountView().setTypeface(Typeface.DEFAULT_BOLD);
        FloatWindowSetting.LJIIIIZZ(getAudienceCountView());
        FloatWindowSetting.LJIIIIZZ(getDiggCountView());
        if (FloatWindowSetting.LJFF()) {
            getBackgroundView().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f3));
        } else {
            getBackgroundView().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f2));
        }
    }
}
