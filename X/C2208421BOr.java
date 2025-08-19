package X;

import com.ss.android.ugc.aweme.homepage.config.TabsPage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208421BOr {
    public static final Map<String, TabsPage> LIZ;

    static {
        TabsPage[] tabsPageArrValues = TabsPage.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(tabsPageArrValues.length), 16));
        for (TabsPage tabsPage : tabsPageArrValues) {
            linkedHashMap.put(tabsPage.getId(), tabsPage);
        }
        LIZ = linkedHashMap;
    }
}
