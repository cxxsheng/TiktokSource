package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10qS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19412910qS {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ() {
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale <= 1.05f) {
            return 1.0f;
        }
        if (currentFontScale > 1.05f && currentFontScale <= 1.225f) {
            return 1.15f;
        }
        return 1.3f;
    }

    public static String LIZIZ(List list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append(((Number) it.next()).intValue());
                sb.append('-');
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static PopupToast LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c5d, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(context, viewInflate);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (textView != null) {
            textView.setText("保存中");
        }
        popupToast.allowClickable();
        popupToast.showToast();
        return popupToast;
    }

    public static void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RotateAnimation rotateAnimation = new RotateAnimation(2.0f, -2.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(100L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new CubicBezierInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        view.clearAnimation();
        view.startAnimation(rotateAnimation);
    }

    public static void LIZJ(String entranceType, String entranceSubType, String functionPosition) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(entranceSubType, "entranceSubType");
        Intrinsics.checkNotNullParameter(functionPosition, "functionPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("entrance_type", entranceType);
        eventMapBuilderNewBuilder.appendParam("entrance_sub_type", entranceSubType);
        eventMapBuilderNewBuilder.appendParam("function_position", functionPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_homepage_function", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "mobEnterEditPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String enterFrom, String enterMethod, String entranceType, String entranceSubType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(entranceSubType, "entranceSubType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("save_type", enterMethod);
        jSONObject.put("entrance_type", entranceType);
        jSONObject.put("entrance_sub_type", entranceSubType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_function_manage", jSONObject, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "mobSaveFunctionManage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, int i2, String enterFrom, String enterMethod, String moduleType, String functionId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("enter_method", enterMethod);
        jSONObject.put("module_type", moduleType);
        jSONObject.put("function_id", functionId);
        jSONObject.put("function_num", i);
        jSONObject.put("is_edit", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("function_manage_bar_show", jSONObject, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "mobFunctionManageBarShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "0");
    }

    public static void LJ(int i, String enterFrom, String moduleType, String editStatus, String index, String entranceType, String entranceSubType) throws JSONException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(editStatus, "editStatus");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(entranceSubType, "entranceSubType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("module_type", moduleType);
        jSONObject.put("function_id", i);
        jSONObject.put("edit_status", editStatus);
        jSONObject.put("index", index);
        jSONObject.put("entrance_type", entranceType);
        jSONObject.put("entrance_sub_type", entranceSubType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("function_manage_click", jSONObject, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "mobFunctionManageClick", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
