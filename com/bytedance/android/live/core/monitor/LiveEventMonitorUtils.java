package com.bytedance.android.live.core.monitor;

import X.C937400aON;
import X.InterfaceC936960aNf;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes16.dex */
public final class LiveEventMonitorUtils {
    public static final List<String> LIZ;
    public static final boolean sCanSlardarReport;

    static {
        new LiveEventMonitorUtils();
        sCanSlardarReport = true;
        LIZ = CollectionsKt__CollectionsKt.mutableListOf("ttlive_network_apm", "tlive_setting_monitor", "widget_unload_data_center_null", "ttlive_audience_enter_room_full_new_all");
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null || !sCanSlardarReport) {
            return false;
        }
        InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class);
        if (interfaceC936960aNf != null && !interfaceC936960aNf.LJJJIL(str) && !LIZ.contains(str)) {
            return false;
        }
        return true;
    }
}
