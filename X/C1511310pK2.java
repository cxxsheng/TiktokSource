package X;

import java.util.LinkedHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511310pK2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String url, String str, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(url, "url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        linkedHashMap.put("status", str3);
        linkedHashMap.put("url", url);
        linkedHashMap.put("duration", String.valueOf(j));
        if (str != null) {
            linkedHashMap.put("message", str);
        }
        if (str2 == null || str2.length() == 0) {
            C2340481Gcl.LIZ.getClass();
            str2 = C2340481Gcl.LJ();
        }
        linkedHashMap.put("gecko_id", str2);
        C1015280cPz.LIZJ("live_life_lynx_view_load", MapsKt__MapsKt.toMap(linkedHashMap));
    }
}
