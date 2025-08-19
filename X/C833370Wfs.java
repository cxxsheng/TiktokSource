package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Wfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833370Wfs extends PopupWindow implements C0L19 {
    public final Activity a;
    public final View b;
    public final DmtTextView c;
    public final DmtTextView d;
    public long e;
    public String f;

    @Override // X.C0L19
    public final void LJII() {
    }

    @Override // X.C0L19
    public final void LJIIIIZZ() {
    }

    @Override // X.C0L19
    public final void LJIIJ() {
    }

    @Override // X.C0L19
    public final void LJIILJJIL() {
    }

    @Override // X.C0L19
    public final void LJIILLIIL() {
    }

    @Override // X.C0L19
    public final void LIZJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    @Override // X.C0L19
    public final void LJIIIZ() {
        LIZ("Calendar");
        LIZIZ(R.string.__res_0x7f110f4c, R.string.__res_0x7f110f4a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // X.C0L19
    public final void LJIIJJI() {
        LIZ("EXTERNAL_STORAGE");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f11863e);
        }
        LIZIZ(R.string.__res_0x7f118644, ((Number) callScope.getCallResult().value).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // X.C0L19
    public final void LJIILIIL() {
        LIZ("ACCESS_FINE_LOCATION");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f115451);
        }
        LIZIZ(R.string.__res_0x7f115456, ((Number) callScope.getCallResult().value).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // X.C0L19
    public final void LJIILL() {
        LIZ("CAMERA");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f110f6a);
        }
        LIZIZ(R.string.__res_0x7f110f6f, ((Number) callScope.getCallResult().value).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // X.C0L19
    public final void LJIIZILJ() {
        LIZ("RECORD_AUDIO");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f1106ac);
        }
        LIZIZ(R.string.__res_0x7f1106b1, ((Number) callScope.getCallResult().value).intValue());
    }

    public final void LIZ(String str) {
        if (Intrinsics.areEqual(this.f, str)) {
            return;
        }
        this.f = str;
        this.e = System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C833370Wfs(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.f = "";
        PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: X.0Wft
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C833370Wfs c833370Wfs = this.a;
                long j = jCurrentTimeMillis - c833370Wfs.e;
                c833370Wfs.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hint_show_time", j);
                jSONObject.put("hint_type", c833370Wfs.f);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("permission_hint_show_event", jSONObject, "com.ss.android.ugc.aweme.compliance.business.permission.PermissionHintPopupWindow", "com.ss.android.ugc.aweme.compliance.business.permission.PermissionHintPopupWindow", "reportPermissionHintShowedTime", "(J)V", "0");
            }
        };
        Object systemService = activity.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d2093, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(viewInflate);
        setWidth(UIUtils.getScreenWidth(activity));
        setHeight(-2);
        setAnimationStyle(R.style.__res_0x7f1209d7);
        setOutsideTouchable(true);
        setOnDismissListener(onDismissListener);
    }

    public final void LIZIZ(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        this.c.setText(this.a.getString(i));
        this.d.setText(this.a.getString(i2));
        Activity activity = this.a;
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 48, 0, 0);
    }

    @Override // X.C0L19
    public final void LJIIL(String title, String content) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        this.c.setText(title);
        this.d.setText(content);
        Activity activity = this.a;
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 48, 0, 0);
    }
}
