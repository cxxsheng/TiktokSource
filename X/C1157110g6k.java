package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157110g6k extends FrameLayout implements InterfaceC1156980g6X {
    public RelativeLayout a;
    public View b;
    public TextView c;
    public InterfaceC1157120g6l d;

    public int getLayout() {
        return R.layout.__res_0x7f0d2355;
    }

    @Override // X.InterfaceC1156830g6I
    public ViewGroup getView() {
        return this;
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
    }

    @Override // X.InterfaceC1156830g6I
    public final void showCloseBtn() {
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissLoadingView() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissRetryView() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowLoadingView() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowRetryView() {
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1156830g6I
    public final void showLoadingView() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void showRetryView() {
        dismissLoadingView();
        View view = this.b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnRetryClickListener(View.OnClickListener onClickListener) {
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
        }
    }

    @Override // X.InterfaceC1156980g6X
    public final void T1(int i) {
        TextView textView;
        TextView textView2 = this.c;
        if ((textView2 == null || textView2.getVisibility() != 0) && (textView = this.c) != null) {
            textView.setVisibility(0);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText(NumberFormat.getPercentInstance().format(Float.valueOf(i / 100.0f)));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.LuckyCatLynxPluginErrorView", "com_bytedance_ug_sdk_luckycat_impl_lynx_LuckyCatLynxPluginErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1157110g6k(Context context) {
        Drawable drawable;
        super(context);
        LayoutInflater.from(getContext()).inflate(getLayout(), this);
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u___res_0x7f0a8b5e);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v60);
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                Resources resources = context2.getResources();
                Context context3 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                drawable = VectorDrawableCompat.create(resources, R.drawable.__res_0x7f084e38, context3.getTheme());
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.LuckyCatLynxPluginErrorView", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                Context context4 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                Resources resources2 = context4.getResources();
                Context context5 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context5, "context");
                drawable = ResourcesCompat.getDrawable(resources2, R.drawable.__res_0x7f084e38, context5.getTheme());
            }
        } else {
            Context context6 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context6, "context");
            Resources resources3 = context6.getResources();
            Context context7 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context7, "context");
            drawable = ResourcesCompat.getDrawable(resources3, R.drawable.__res_0x7f084e38, context7.getTheme());
        }
        imageView.setImageDrawable(drawable);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py6);
        InterfaceC1157120g6l luckyCatLottieAnimationView = LuckyCatConfigManager.getInstance().getLuckyCatLottieAnimationView(getContext());
        this.d = luckyCatLottieAnimationView;
        if (luckyCatLottieAnimationView != null) {
            LottieAnimationView realView = luckyCatLottieAnimationView.getRealView();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C1156720g67.LIZ(getContext(), 80.0f), (int) C1156720g67.LIZ(getContext(), 100.0f));
            layoutParams.addRule(2, R.id.py5);
            layoutParams.bottomMargin = (int) C1156720g67.LIZ(getContext(), 6.0f);
            layoutParams.addRule(14);
            RelativeLayout relativeLayout = this.a;
            if (relativeLayout != null) {
                relativeLayout.addView(realView, layoutParams);
            }
        }
        InterfaceC1157120g6l interfaceC1157120g6l = this.d;
        if (interfaceC1157120g6l != null) {
            interfaceC1157120g6l.LIZIZ();
        }
        InterfaceC1157120g6l interfaceC1157120g6l2 = this.d;
        if (interfaceC1157120g6l2 != null) {
            interfaceC1157120g6l2.LIZ();
        }
        InterfaceC1157120g6l interfaceC1157120g6l3 = this.d;
        if (interfaceC1157120g6l3 != null) {
            interfaceC1157120g6l3.playAnimation();
        }
    }
}
