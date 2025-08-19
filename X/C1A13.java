package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("im_performance_mob_add_ram")
/* renamed from: X.1A13, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A13 {

    @Group(isDefault = true, value = "关闭")
    public static final C1A12 LIZ = new C1A12(false, new int[]{15, 16, 17, 18, 19, 20, 21, 22, 23, 24}, MapsKt__MapsKt.mapOf(TuplesKt.to("10", "javaRam"), TuplesKt.to("13", "remainRam"), TuplesKt.to("14", "maxRam"), TuplesKt.to("15", "gcCount"), TuplesKt.to("16", "gcTime"), TuplesKt.to("17", "allocGcCount"), TuplesKt.to("18", "allocGcTime"), TuplesKt.to("19", "mainAllocGcCount"), TuplesKt.to("20", "mainAllocGcCount"), TuplesKt.to("21", "gcEndRamOver80"), TuplesKt.to("22", "gcEndRamOver90"), TuplesKt.to("23", "gcEndLargeRamOver80"), TuplesKt.to("24", "gcEndLargeRamOver90"), TuplesKt.to("25", "largeObjPercent")), 0.01d);

    public static C1A12 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1A12 c1a12 = LIZ;
        C1A12 c1a122 = (C1A12) settingsManager.getValueSafely("im_performance_mob_add_ram", C1A12.class, c1a12);
        if (c1a122 != null) {
            return c1a122;
        }
        return c1a12;
    }
}
