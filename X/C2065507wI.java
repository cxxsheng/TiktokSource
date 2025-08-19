package X;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.07wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2065507wI {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_familiar"});

    public static boolean LIZ(HashMap map) {
        Object obj;
        if (map != null && (obj = map.get("detail_enter_page")) != null) {
            return !LIZ.contains(obj);
        }
        return false;
    }
}
