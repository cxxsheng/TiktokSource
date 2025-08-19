package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.05nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1502205nd extends FrameLayout implements InterfaceC1214210haq {
    public Map<Integer, View> a;
    public View b;

    @Override // X.InterfaceC1214210haq
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1214210haq
    public final void hideError() {
        ViewExtensionsKt.makeGone(LIZ(R.id.error_view));
    }

    @Override // X.InterfaceC1214210haq
    public final void showError() {
        ViewExtensionsKt.LJIIIIZZ(LIZ(R.id.error_view));
    }

    @Override // X.InterfaceC1214210haq
    public final void showLoading() {
        ViewExtensionsKt.LJIIIIZZ(LIZ(R.id.loading_view));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WTf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Animation animation;
                View view = this.a.b;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                C1502205nd c1502205nd = this.a;
                View view2 = c1502205nd.b;
                if (view2 != null && (animation = view2.getAnimation()) != null) {
                    if (!animation.hasStarted() || animation.hasEnded()) {
                        animation.start();
                        return;
                    }
                    return;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(-c1502205nd.getWidth(), c1502205nd.getWidth(), 0.0f, 0.0f);
                translateAnimation.setDuration(1000L);
                translateAnimation.setRepeatCount(-1);
                translateAnimation.setRepeatMode(1);
                translateAnimation.setInterpolator(new LinearInterpolator());
                View view3 = c1502205nd.b;
                if (view3 != null) {
                    view3.setAnimation(translateAnimation);
                }
                translateAnimation.start();
            }
        });
    }

    @Override // X.InterfaceC1214210haq
    public final void hideLoading() {
        Animation animation;
        ViewExtensionsKt.makeGone(LIZ(R.id.loading_view));
        View view = this.b;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View view2 = this.b;
        if (view2 != null && (animation = view2.getAnimation()) != null) {
            animation.cancel();
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setAnimation(null);
        }
    }

    @Override // X.InterfaceC1214210haq
    public void setOnRetryClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((DuxVacantView) LIZ(R.id.error_view)).setOnGuideBtnClickListener(new ACListenerS40S0100000_2(action, 4518));
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sta12.SearchWebViewStatusView", "com_ss_android_ugc_aweme_discover_ui_status_SearchWebViewStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1502205nd(Context context) throws Throwable {
        String str;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d323e, this, true);
        DuxVacantView duxVacantView = (DuxVacantView) LIZ(R.id.error_view);
        String string = context.getString(R.string.__res_0x7f117947);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxVacantView.setTitle(string);
        duxVacantView.getTitleView().setTextSize(1, 17.0f);
        duxVacantView.setStatusImage(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0816fe));
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.LARGE);
        duxVacantView.disableAutoFitImageSize();
        duxVacantView.getBtnView().setText(R.string.__res_0x7f117949);
        duxVacantView.getSolutionEntranceView().setVisibility(8);
        ((ImageView) LIZ(R.id.loading_view)).setScaleType(ImageView.ScaleType.FIT_XY);
        if (C0Z8X.LIZ(getContext())) {
            str = "#14FFFFFF";
        } else {
            str = "#8FFFFFFF";
        }
        View frameLayout = new FrameLayout(getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), 0});
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
        layoutParams.gravity = 16;
        addView(frameLayout, layoutParams);
        this.b = frameLayout;
    }
}
