package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.02Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C620002Nf {
    public static final /* synthetic */ int LIZ = 0;

    public static Boolean LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        boolean z = true;
        if (obj instanceof Number) {
            if (((Number) obj).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return Boolean.valueOf(StringsKt__StringsJVMKt.equals((String) obj, "true", true));
    }

    public static JSONArray LIZIZ(Object obj) {
        boolean z;
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof String) {
            if (((CharSequence) obj).length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (!StringsKt__StringsKt.isBlank(r1))) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
                Intrinsics.checkNotNullExpressionValue(((String) obj).toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
                if (!Intrinsics.areEqual("null", r1)) {
                    try {
                        return new JSONArray((String) obj);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.cli2.co.api.MLConst", "tjsonar", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return null;
    }

    public static Number LIZJ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return (Number) obj;
        }
        boolean z = false;
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1;
            }
            return 0;
        }
        if (obj instanceof String) {
            if (((CharSequence) obj).length() > 0) {
                z = true;
            }
            if (z && (!StringsKt__StringsKt.isBlank(r1)) && !StringsKt__StringsJVMKt.equals((String) obj, "null", true)) {
                try {
                    return Double.valueOf(Double.parseDouble((String) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.cli2.co.api.MLConst", "tnum", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }
}
