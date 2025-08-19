package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934830aKE {
    public static final List<String> LIZ = new ArrayList();

    public static void LIZ(String activityName, boolean z) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        if (z) {
            return;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "normal_splash_show_top_vc", null, null, null, null, "splash", 60));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("top_vc", activityName);
        c1570200qr1LIZ.LJIILIIL.LIZ(linkedHashMap);
        c1570200qr1LIZ.LIZIZ();
    }
}
