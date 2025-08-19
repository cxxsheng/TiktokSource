package X;

import com.bytedance.ies.xelement.overlay.LynxOverlayDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WS0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WS0 {
    public static final List<C827640WRz> LIZ = new ArrayList();
    public static int LIZIZ;

    public static void LIZIZ(String str) {
        if (str != null) {
            Iterator it = ((ArrayList) LIZ).iterator();
            while (it.hasNext()) {
                C827640WRz c827640WRz = (C827640WRz) it.next();
                if (Intrinsics.areEqual(c827640WRz.LIZ, str)) {
                    ((ArrayList) LIZ).remove(c827640WRz);
                    return;
                }
            }
        }
    }

    public static String LIZ(String str, LynxOverlayDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (str == null) {
            StringBuilder sb = new StringBuilder("default_overlay_id_");
            int i = LIZIZ;
            LIZIZ = i + 1;
            sb.append(i);
            str = sb.toString();
            Intrinsics.checkNotNullExpressionValue(str, "StringBuilder(DEFAULT_OV… sCurrentId++).toString()");
        }
        ((ArrayList) LIZ).add(0, new C827640WRz(str, dialog));
        return str;
    }
}
