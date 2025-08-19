package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19809412Vt {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String... strArray) {
        Intrinsics.checkNotNullParameter(strArray, "strArray");
        for (String str : strArray) {
            if (str != null && str.length() != 0) {
                return str;
            }
        }
        return "";
    }

    public static Integer LIZ(String str) {
        boolean z;
        MatchResult matchResultFind$default;
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        String value;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (matchResultFind$default = Regex.find$default(new Regex("\"rit\":(\\d+)"), str, 0, 2, null)) == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(1)) == null || (value = matchGroup.getValue()) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(value);
    }

    public static boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String scheme = Uri.parse(str).getScheme();
        if (C0WAV.LIZ().optInt("enable_quick_app", 0) == 0) {
            if (!Intrinsics.areEqual("hap", scheme) && !Intrinsics.areEqual("hwfastapp", scheme)) {
                return false;
            }
        } else {
            if (Intrinsics.areEqual("hap", scheme) || Intrinsics.areEqual("hwfastapp", scheme) || StringsKt__StringsJVMKt.startsWith$default(str, "http://hapjs.org/app", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "https://hapjs.org/app", false, 2, null)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final JSONObject LIZLLL(JSONObject... jsonList) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(jsonList, "jsonList");
        JSONObject jSONObject = new JSONObject();
        if (jsonList.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            for (JSONObject jSONObject2 : jsonList) {
                if (jSONObject2 != null) {
                    try {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObject2.get(next));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.ut.ToolUtils", "copyJson", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static long LJ(JSONObject jSONObject, String str) throws NumberFormatException {
        long j = 0;
        if (jSONObject == null) {
            return 0L;
        }
        String value = jSONObject.optString(str);
        try {
            Intrinsics.checkNotNullExpressionValue(value, "value");
            j = Long.parseLong(value);
            return j;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.ut.ToolUtils", "optlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return j;
        }
    }
}
