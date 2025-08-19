package X;

import android.R;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.11kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19629211kF {
    public final int LIZ;
    public final int LIZIZ;

    public final Drawable LIZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C826900WPd.LIZIZ(8.0f));
        gradientDrawable.setColor(this.LIZIZ);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(C826900WPd.LIZIZ(8.0f));
        gradientDrawable2.setColor(this.LIZ);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{gradientDrawable2, new ClipDrawable(gradientDrawable, 3, 1)}).toArray(new Drawable[0]));
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public static String LIZIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null) && str.length() == 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append((Object) str.subSequence(7, 9));
            sb.append((Object) str.subSequence(1, 7));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static int LIZJ(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
    }

    public C19629211kF(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4;
        String strLIZIZ5;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString3;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString4;
        JSONObject jSONObjectOptJSONObject6;
        String strOptString5;
        JSONObject jSONObjectOptJSONObject7;
        String strOptString6;
        String strLIZIZ6 = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("button_configs");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("support");
            if (jSONObjectOptJSONObject8 != null) {
                jSONObjectOptJSONObject8.optString("text");
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject.optJSONObject("support");
            if (jSONObjectOptJSONObject9 != null) {
                jSONObjectOptJSONObject9.optString("sub_text");
            }
        }
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject.optJSONObject("unsupport");
            if (jSONObjectOptJSONObject10 != null) {
                jSONObjectOptJSONObject10.optString("text");
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject.optJSONObject("open");
            if (jSONObjectOptJSONObject11 != null) {
                jSONObjectOptJSONObject11.optString("text");
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject.optJSONObject("install");
            if (jSONObjectOptJSONObject12 != null) {
                jSONObjectOptJSONObject12.optString("text");
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject.optJSONObject("update");
            if (jSONObjectOptJSONObject13 != null) {
                jSONObjectOptJSONObject13.optString("text");
            }
            JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject.optJSONObject("downloading");
            if (jSONObjectOptJSONObject14 != null) {
                jSONObjectOptJSONObject14.optString("text");
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject.optJSONObject("pause");
            if (jSONObjectOptJSONObject15 != null) {
                jSONObjectOptJSONObject15.optString("text");
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObjectOptJSONObject.optJSONObject("waitWifi");
            if (jSONObjectOptJSONObject16 != null) {
                jSONObjectOptJSONObject16.optString("text");
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObjectOptJSONObject.optJSONObject("retry");
            if (jSONObjectOptJSONObject17 != null) {
                jSONObjectOptJSONObject17.optString("text");
            }
        }
        if (jSONObject2 != null && (jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("support")) != null && (strOptString6 = jSONObjectOptJSONObject7.optString("progress_color")) != null) {
            strLIZIZ = LIZIZ(strOptString6);
        } else {
            strLIZIZ = null;
        }
        this.LIZ = LIZJ(strLIZIZ, "#57FE2C55");
        if (jSONObject2 != null && (jSONObjectOptJSONObject6 = jSONObject2.optJSONObject("support")) != null && (strOptString5 = jSONObjectOptJSONObject6.optString("text_color")) != null) {
            strLIZIZ2 = LIZIZ(strOptString5);
        } else {
            strLIZIZ2 = null;
        }
        LIZJ(strLIZIZ2, "#FFFFFFFF");
        if (jSONObject2 != null && (jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("support")) != null && (strOptString4 = jSONObjectOptJSONObject5.optString("sub_text_color")) != null) {
            strLIZIZ3 = LIZIZ(strOptString4);
        } else {
            strLIZIZ3 = null;
        }
        LIZJ(strLIZIZ3, "#B2FFFFFF");
        if (jSONObject2 != null && (jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("support")) != null && (strOptString3 = jSONObjectOptJSONObject4.optString("background_color")) != null) {
            strLIZIZ4 = LIZIZ(strOptString3);
        } else {
            strLIZIZ4 = null;
        }
        this.LIZIZ = LIZJ(strLIZIZ4, "#FFFE2C55");
        if (jSONObject2 != null && (jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("unsupport")) != null && (strOptString2 = jSONObjectOptJSONObject3.optString("background_color")) != null) {
            strLIZIZ5 = LIZIZ(strOptString2);
        } else {
            strLIZIZ5 = null;
        }
        LIZJ(strLIZIZ5, "#0D161823");
        if (jSONObject2 != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("unsupport")) != null && (strOptString = jSONObjectOptJSONObject2.optString("text_color")) != null) {
            strLIZIZ6 = LIZIZ(strOptString);
        }
        LIZJ(strLIZIZ6, "#57161823");
    }
}
