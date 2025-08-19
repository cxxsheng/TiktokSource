package X;

import com.im.platform.PlatformAbility;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742570vL2 {
    public static final Map<String, C1742620vL7> LIZ = new LinkedHashMap();

    public static void LIZIZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C1742620vL7 c1742620vL7 = (C1742620vL7) ((LinkedHashMap) LIZ).get(page);
        if (c1742620vL7 != null) {
            c1742620vL7.LIZLLL = System.currentTimeMillis();
        }
    }

    public static void LIZJ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C1742620vL7 c1742620vL7 = (C1742620vL7) ((LinkedHashMap) LIZ).get(page);
        if (c1742620vL7 != null) {
            c1742620vL7.LIZJ = System.currentTimeMillis();
        }
    }

    public static void LIZLLL(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C1742620vL7 c1742620vL7 = (C1742620vL7) ((LinkedHashMap) LIZ).get(page);
        if (c1742620vL7 != null) {
            c1742620vL7.LIZIZ = System.currentTimeMillis();
        }
    }

    public static void LJ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C1742620vL7 c1742620vL7 = new C1742620vL7();
        c1742620vL7.LIZ = System.currentTimeMillis();
        LIZ.put(page, c1742620vL7);
    }

    public static void LIZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C1742620vL7 c1742620vL7 = (C1742620vL7) ((LinkedHashMap) LIZ).get(page);
        if (c1742620vL7 != null) {
            c1742620vL7.LJ = System.currentTimeMillis();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJIJJLI(c1742620vL7.LIZIZ - c1742620vL7.LIZ, "pre_create_tms");
            c1849320y7DLJI.LJIJJLI(c1742620vL7.LIZJ - c1742620vL7.LIZIZ, "on_create_tms");
            c1849320y7DLJI.LJIJJLI(c1742620vL7.LIZLLL - c1742620vL7.LIZJ, "fetch_first_page_data_tms");
            c1849320y7DLJI.LJIJJLI(c1742620vL7.LJ - c1742620vL7.LIZLLL, "render_first_page_tms");
            c1849320y7DLJI.LJIJJLI(c1742620vL7.LJ - c1742620vL7.LIZ, "total_duration");
            mobEvent.onEventV3(page, c1849320y7DLJI.builder());
        }
    }
}
