package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("xiaomi_permission_widget_optimize")
/* renamed from: X.0f35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116400f35 {
    public static final C1116410f36 LIZ;

    static {
        C1116410f36 c1116410f36 = (C1116410f36) ABManager.getInstance().getValueSafely(true, "xiaomi_permission_widget_optimize", 31744, C1116410f36.class, null);
        if (c1116410f36 == null) {
            c1116410f36 = null;
        }
        LIZ = c1116410f36;
    }

    public static void LIZ(C1116380f33 c1116380f33) {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(c1116380f33, "<this>");
        String stringAppName = AppContextManager.INSTANCE.getStringAppName();
        C1116410f36 c1116410f36 = LIZ;
        if (c1116410f36 != null) {
            String strLJ = c1116410f36.LJ();
            String str = "";
            if (strLJ == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJ, "{app_name}", stringAppName, false, 4, (Object) null)) == null) {
                strReplace$default = "";
            }
            String strLIZ = c1116410f36.LIZ();
            if (strLIZ == null || (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strLIZ, "{app_name}", stringAppName, false, 4, (Object) null)) == null) {
                strReplace$default2 = "";
            }
            String strLIZLLL = c1116410f36.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLIZIZ = c1116410f36.LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            c1116380f33.LIZIZ(strReplace$default, strReplace$default2, strLIZLLL, str);
        }
    }
}
