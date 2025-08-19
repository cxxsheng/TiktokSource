package com.byted.cast.common.config;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public final class PresetCastConfig {
    public static Map<String, Object> generateDefaultSinkPresetCastConfig() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("ByteCast.EnableDnssd", bool);
        map.put("ByteCast.EnableJmDNS", bool);
        map.put("ByteCast.EnableBle", bool);
        Boolean bool2 = Boolean.TRUE;
        map.put("ByteCast.EnableSinkSsdp", bool2);
        map.put("ByteCast.EnableSinkBDLinkSsdpBroadcast", bool2);
        return map;
    }

    public static Map<String, Object> generateDefaultSourcePresetCastConfig() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("ByteCast.EnableDnssd", bool);
        map.put("ByteCast.EnableJmDNS", bool);
        map.put("ByteCast.EnableBle", bool);
        map.put("ByteCast.DLNACache", bool);
        map.put("ByteCast.DLNASearch", bool);
        Boolean bool2 = Boolean.TRUE;
        map.put("ByteCast.EnableBroadCastSearch", bool2);
        map.put("ByteCast.EnableDeviceOffline", bool2);
        map.put("ByteCast.DlnaOfflineInterval", 30);
        map.put("ByteCast.BdlinkOfflineInterval", 30);
        map.put("ByteCast.BdlinkEnableQuickQuery", bool2);
        map.put("ByteCast.BdlinkEnableDiskCache", bool2);
        map.put("ByteCast.EnableSsdpSearch", bool);
        map.put("ByteCast.EnableSsdpCycleSearch", bool);
        map.put("ByteCast.EnableSourceBDLinkIPv6", bool);
        map.put("ByteCast.EnableSourceDlnaIPv6", bool);
        map.put("ByteCast.EnableSourceBDLinkSsdpBroadcast", bool2);
        map.put("ByteCast.EnableDlnaNewDeviceOffline", bool2);
        return map;
    }
}
