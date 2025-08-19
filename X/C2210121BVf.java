package X;

import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210121BVf {
    public static final Map<MultiTabBubble, InterfaceC2210461BWn> LIZ = new LinkedHashMap();
    public static InterfaceC2210571BWy LIZIZ;

    @JvmStatic
    public static final void LIZJ(MultiTabBubble name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ.remove(name);
    }

    public static boolean LIZIZ(String tabId) {
        int iLIZIZ;
        int iLIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!C1BXN.LIZIZ.S7()) {
            return true;
        }
        InterfaceC2210571BWy interfaceC2210571BWy = LIZIZ;
        if (interfaceC2210571BWy != null) {
            iLIZIZ = interfaceC2210571BWy.LIZIZ(tabId);
        } else {
            iLIZIZ = -1;
        }
        InterfaceC2210571BWy interfaceC2210571BWy2 = LIZIZ;
        if (interfaceC2210571BWy2 != null) {
            iLIZ = interfaceC2210571BWy2.LIZ(tabId);
        } else {
            iLIZ = -1;
        }
        if (iLIZIZ != -1 && iLIZ != -1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(MultiTabBubble name, InterfaceC2210461BWn window) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(window, "window");
        LIZ.put(name, window);
    }
}
