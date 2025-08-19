package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ksa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340530ksa {
    public static final String LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return LIZLLL(effect, "AIType");
    }

    public static final String LJ(String str) {
        if (Intrinsics.areEqual(str, "ai_generated") || Intrinsics.areEqual(str, "") || str == null) {
            return "sticker_aigc";
        }
        return str;
    }

    public static final boolean LIZIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean(str2, false);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.sti8", "gbooex", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static final String LIZLLL(Effect effect, String str) {
        String strOptString = null;
        if (effect == null) {
            return null;
        }
        if (!TextUtils.isEmpty(effect.getSdkExtra())) {
            try {
                strOptString = new JSONObject(effect.getSdkExtra()).optString(str);
                return strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.sti8", "gstrsdkex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public static final String LIZJ(String str, String str2, String str3) {
        JSONObject jSONObject;
        String strOptString;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.sti8", "gstrex", "org/json/JSONException", ProfileManager.VERSION);
                return str3;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null && (strOptString = jSONObject.optString(str2)) != null) {
            return strOptString;
        }
        return str3;
    }
}
