package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1501705nY extends FrameLayout implements InterfaceC1214210haq {
    public Map<Integer, View> a;

    @Override // X.InterfaceC1214210haq
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1214210haq
    public final void hideLoading() {
    }

    @Override // X.InterfaceC1214210haq
    public final void showLoading() {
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
    public void setOnRetryClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((DuxVacantView) LIZ(R.id.error_view)).setOnGuideBtnClickListener(new ACListenerS40S0100000_2(action, 3671));
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.error_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.error_view);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.error_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.SearchAiWebViewStatusView", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiWebViewStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1501705nY(Context context) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f24, this, true);
        DuxVacantView duxVacantView = (DuxVacantView) LIZ(R.id.error_view);
        ViewExtensionsKt.makeGone(duxVacantView.getStatusImageView());
        String string = context.getString(R.string.__res_0x7f1177f8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxVacantView.setTitle(string);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setTextSize(1, 17.0f);
        titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        String string2 = context.getString(R.string.__res_0x7f1177f7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxVacantView.setDesc(string2);
        TextView descView = duxVacantView.getDescView();
        descView.setTextSize(1, 14.0f);
        descView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.setText(R.string.__res_0x7f1177f6);
        btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams2);
        duxVacantView.getSolutionEntranceView().setVisibility(8);
    }
}
