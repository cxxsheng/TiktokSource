package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1501505nW extends FrameLayout implements InterfaceC1214210haq {
    public Map<Integer, View> a;

    @Override // X.InterfaceC1214210haq
    public View getView() {
        return this;
    }

    private final String getLottieFile() {
        if (TiktokSkinHelper.isNightMode()) {
            return "lottie/search_ai_card_loading_progress_night.json";
        }
        return "lottie/search_ai_card_loading_progress.json";
    }

    @Override // X.InterfaceC1214210haq
    public final void hideError() {
        ViewExtensionsKt.makeGone(LIZ(R.id.error_view));
    }

    @Override // X.InterfaceC1214210haq
    public final void hideLoading() {
        ViewExtensionsKt.makeGone(LIZ(R.id.loading_view));
    }

    @Override // X.InterfaceC1214210haq
    public final void showError() {
        ViewExtensionsKt.LJIIIIZZ(LIZ(R.id.error_view));
    }

    @Override // X.InterfaceC1214210haq
    public final void showLoading() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) LIZ(R.id.loading_view);
        ViewExtensionsKt.LJIIIIZZ(lottieAnimationView);
        lottieAnimationView.playAnimation();
    }

    @Override // X.InterfaceC1214210haq
    public void setOnRetryClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((DuxVacantView) LIZ(R.id.error_view)).setOnGuideBtnClickListener(new ACListenerS40S0100000_2(action, 4517));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sta12.SearchTopOneCanvasWebViewStatusView", "com_ss_android_ugc_aweme_discover_ui_status_SearchTopOneCanvasWebViewStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1501505nW(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d31e5, this, true);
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
        LottieAnimationView lottieAnimationView = (LottieAnimationView) LIZ(R.id.loading_view);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_START);
        lottieAnimationView.setAnimation(getLottieFile());
    }
}
