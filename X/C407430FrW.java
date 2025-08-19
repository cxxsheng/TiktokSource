package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0FrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407430FrW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = null;
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("is_ecom_live", "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = null;
            }
            if (strOptString != null && strOptString.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                String strOptString2 = jSONObject.optString("g_is_ecom_live", "");
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    z4 = true;
                }
                if (z4) {
                    str2 = strOptString2;
                }
                if (str2 != null) {
                    return str2;
                }
            }
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.log.liv301", "gisecliv", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        String str = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("is_ecom_live", "");
            Intrinsics.checkNotNull(strOptString);
            boolean z3 = true;
            if (strOptString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = null;
            }
            if (strOptString != null && strOptString.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String strOptString2 = jSONObject.optString("g_is_ecom_live", "");
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() <= 0) {
                    z3 = false;
                }
                if (z3) {
                    str = strOptString2;
                }
                if (str != null) {
                    return str;
                }
            }
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.log.liv301", "gisecliv", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
