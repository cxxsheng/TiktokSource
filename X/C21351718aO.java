package X;

import android.graphics.Rect;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.18aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21351718aO {
    @JvmStatic
    public static C21351818aP LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C21351818aP c21351818aP = new C21351818aP();
        String strOptString = jSONObject.optString("button_text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(KEY_BUTTON_TEXT)");
        c21351818aP.LJII = strOptString;
        String strOptString2 = jSONObject.optString("first_shake_text");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(KEY_FIRST_SHAKE_TEXT)");
        c21351818aP.LJIIIIZZ = strOptString2;
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("second_shake_text"), "jsonObject.optString(KEY_SECOND_SHAKE_TEXT)");
        String strOptString3 = jSONObject.optString("background_color");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(KEY_BACKGROUND_COLOR)");
        c21351818aP.LJFF = strOptString3;
        String strOptString4 = jSONObject.optString("calc_background_color");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(KEY_CALC_BACKGROUND_COLOR)");
        c21351818aP.LJI = strOptString4;
        c21351818aP.LJIIIZ = jSONObject.optInt("style_edition", 0);
        c21351818aP.LJIIJJI = jSONObject.optInt("button_width");
        c21351818aP.LJIIJ = jSONObject.optInt("button_height");
        c21351818aP.LJIIL = jSONObject.optInt("title_size", 0);
        c21351818aP.LJIILIIL = jSONObject.optInt("bottom_margin", 0) / 100.0f;
        c21351818aP.LJIILJJIL = jSONObject.optBoolean("enable_click", false);
        String strOptString5 = jSONObject.optString("sub_button_text");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "jsonObject.optString(KEY_SUB_BUTTON_TEXT)");
        c21351818aP.LJIILL = strOptString5;
        c21351818aP.LJIIZILJ = C21352118aS.LIZ(jSONObject.optJSONObject("sensitivity_info"));
        if (c21351818aP.LJIIL <= 0) {
            c21351818aP.LJIIL = 18;
        }
        if (c21351818aP.LJIIIZ == 0 && (!StringsKt__StringsKt.isBlank(c21351818aP.LJI))) {
            c21351818aP.LJIIIZ = 1;
        }
        if (c21351818aP.LJIIIZ == 2 && (!StringsKt__StringsKt.isBlank(c21351818aP.LJI))) {
            String str = c21351818aP.LJI;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c21351818aP.LJFF = str;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click_extra_size");
        if (jSONObjectOptJSONObject != null) {
            Rect rect = c21351818aP.LIZ;
            rect.left = jSONObjectOptJSONObject.optInt("left");
            rect.top = jSONObjectOptJSONObject.optInt("top");
            rect.right = jSONObjectOptJSONObject.optInt("right");
            rect.bottom = jSONObjectOptJSONObject.optInt("bottom");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("breath_extra_size");
        if (jSONObjectOptJSONObject2 != null) {
            Rect rect2 = c21351818aP.LIZIZ;
            rect2.left = RangesKt___RangesKt.coerceAtLeast(jSONObjectOptJSONObject2.optInt("left"), 0);
            rect2.top = RangesKt___RangesKt.coerceAtLeast(jSONObjectOptJSONObject2.optInt("top"), 0);
            rect2.right = RangesKt___RangesKt.coerceAtLeast(jSONObjectOptJSONObject2.optInt("right"), 0);
            rect2.bottom = RangesKt___RangesKt.coerceAtLeast(jSONObjectOptJSONObject2.optInt("bottom"), 0);
        }
        String strOptString6 = jSONObject.optString("breath_color");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "jsonObject.optString(KEY_BREATH_COLOR)");
        c21351818aP.LIZJ = strOptString6;
        c21351818aP.LJ = RangesKt___RangesKt.coerceAtLeast(jSONObject.optDouble("border_width", 0.0d), 0.0d);
        String strOptString7 = jSONObject.optString("border_color");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "jsonObject.optString(KEY_BORDER_COLOR)");
        c21351818aP.LIZLLL = strOptString7;
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("open_url"), "jsonObject.optString(\"open_url\")");
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("web_url"), "jsonObject.optString(\"web_url\")");
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("web_title"), "jsonObject.optString(\"web_title\")");
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("mp_url"), "jsonObject.optString(\"mp_url\")");
        c21351818aP.LJIILLIIL = SplashAdLiveParam.Companion.LIZ(jSONObject.optJSONObject("live_param"));
        return c21351818aP;
    }
}
