package X;

import com.ss.android.message.util.ToolUtils;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0I28, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I28 {
    public static String LIZ = "";

    public static boolean LIZ() {
        boolean z;
        if (LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return StringsKt__StringsJVMKt.endsWith$default(LIZ, ":widgetProvider", false, 2, null);
        }
        String strLJIIIIZZ = ToolUtils.LJIIIIZZ(C0HAY.LIZ);
        if (strLJIIIIZZ != null) {
            LIZ = strLJIIIIZZ;
            if (StringsKt__StringsJVMKt.endsWith$default(strLJIIIIZZ, ":widgetProvider", false, 2, null)) {
                return true;
            }
        }
        return false;
    }
}
