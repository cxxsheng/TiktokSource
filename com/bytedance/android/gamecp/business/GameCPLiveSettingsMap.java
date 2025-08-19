package com.bytedance.android.gamecp.business;

import X.C11R6;
import X.C11R7;
import X.C11R8;
import X.C11R9;
import X.C11RA;
import X.C11RB;
import X.C1921210zzA;
import X.C1921330zzM;
import X.C1921380zzR;
import X.C1921620zzp;
import X.C192180100h;
import X.C192184100l;
import X.C19541211Qp;
import X.C279970ArQ;
import X.C281130AtI;
import X.C406330Fpk;
import X.C406340Fpl;
import com.bytedance.android.gamecp.business.download.DownloadMultiCDNOpt;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNConfig;
import com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNHostConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameCPLiveSettingsMap extends ConcurrentHashMap<String, Object> {
    public static final C11RB Companion = new Object() { // from class: X.11RB
    };
    public static final GameCPLiveSettingsMap instance = new GameCPLiveSettingsMap();

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public final C11R9 LIZ() {
        C11R8 c11r8 = C11R8.LIZ;
        String name = c11r8.getName();
        Object obj = super.get((Object) name);
        if (obj instanceof C11R9) {
            return (C11R9) obj;
        }
        C11R9 value = c11r8.getValue();
        put(name, value);
        Intrinsics.checkNotNull(value);
        return value;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public Object get(String key) {
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = super.get((Object) key);
        if (obj != null) {
            return obj;
        }
        C1921330zzM c1921330zzM = C1921330zzM.LIZ;
        if (Intrinsics.areEqual(key, c1921330zzM.getName())) {
            value = c1921330zzM.getValue();
        } else {
            C11R6 c11r6 = C11R6.LIZ;
            if (Intrinsics.areEqual(key, c11r6.getName())) {
                value = c11r6.getValue();
            } else {
                C11R7 c11r7 = new SettingKey<C281130AtI>() { // from class: X.11R7
                    {
                        new C281130AtI();
                        new C281130AtI();
                    }
                };
                if (Intrinsics.areEqual(key, c11r7.getName())) {
                    value = c11r7.getValue().LIZ();
                } else if (Intrinsics.areEqual(key, "close_request")) {
                    value = Boolean.valueOf(LIZ().LIZ());
                } else if (Intrinsics.areEqual(key, "open_log")) {
                    value = Boolean.valueOf(LIZ().LIZIZ());
                } else {
                    C1921620zzp c1921620zzp = new SettingKey<Boolean>() { // from class: X.0zzp
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    };
                    if (Intrinsics.areEqual(key, c1921620zzp.getName())) {
                        value = c1921620zzp.getValue();
                    } else {
                        C19541211Qp c19541211Qp = C19541211Qp.LIZ;
                        if (Intrinsics.areEqual(key, c19541211Qp.getName())) {
                            value = c19541211Qp.getValue();
                        } else {
                            C406330Fpk c406330Fpk = C406330Fpk.LIZ;
                            value = null;
                            if (Intrinsics.areEqual(key, c406330Fpk.getName())) {
                                Lazy lazy = DownloadMultiCDNOpt.LIZ;
                                GDownloadMultiCDNConfig value2 = c406330Fpk.getValue();
                                List<GDownloadMultiCDNHostConfig> cdnHostList = value2.getCdnHostList();
                                if (cdnHostList != null && !cdnHostList.isEmpty()) {
                                    Intrinsics.checkNotNull(value2);
                                    value = DownloadMultiCDNOpt.LIZIZ(value2);
                                } else {
                                    if (value2.getCdnHostList() == null) {
                                        value2.setCdnHostList(new ArrayList());
                                    }
                                    GDownloadMultiCDNHostConfig gDownloadMultiCDNHostConfig = new GDownloadMultiCDNHostConfig("", new ArrayList());
                                    if (gDownloadMultiCDNHostConfig.getSupCDNList() == null) {
                                        gDownloadMultiCDNHostConfig.setSupCDNList(new ArrayList());
                                    }
                                    String mainHost = gDownloadMultiCDNHostConfig.getMainHost();
                                    if (mainHost == null || mainHost.length() == 0) {
                                        gDownloadMultiCDNHostConfig.setMainHost("lf3-apk-channel.bytesmanager.com");
                                    }
                                    List<String> supCDNList = gDownloadMultiCDNHostConfig.getSupCDNList();
                                    if (supCDNList != null && supCDNList.isEmpty()) {
                                        int strategy = value2.getStrategy();
                                        if (strategy != 1) {
                                            if (strategy != 2) {
                                                if (strategy == 3) {
                                                    supCDNList.add("lf6-apk-channel.bytesmanager.com");
                                                    supCDNList.add("lf9-apk-open.bytesmanager.com");
                                                }
                                            } else {
                                                supCDNList.add("lf9-apk-open.bytesmanager.com");
                                            }
                                        } else {
                                            supCDNList.add("lf6-apk-channel.bytesmanager.com");
                                        }
                                    }
                                    List<GDownloadMultiCDNHostConfig> cdnHostList2 = value2.getCdnHostList();
                                    if (cdnHostList2 != null) {
                                        cdnHostList2.add(gDownloadMultiCDNHostConfig);
                                    }
                                    Intrinsics.checkNotNull(value2);
                                    value = DownloadMultiCDNOpt.LIZIZ(value2);
                                }
                            } else {
                                C406340Fpl c406340Fpl = C406340Fpl.LIZ;
                                if (Intrinsics.areEqual(key, c406340Fpl.getName())) {
                                    value = c406340Fpl.getValue();
                                } else {
                                    C1921380zzR c1921380zzR = new SettingKey<Integer>() { // from class: X.0zzR
                                    };
                                    if (Intrinsics.areEqual(key, c1921380zzR.getName())) {
                                        value = c1921380zzR.getValue();
                                    } else {
                                        C192180100h c192180100h = C192180100h.LIZ;
                                        if (Intrinsics.areEqual(key, c192180100h.getName())) {
                                            value = c192180100h.getValue();
                                        } else {
                                            C11RA c11ra = new SettingKey<C279970ArQ>() { // from class: X.11RA
                                                {
                                                    new C279970ArQ();
                                                }
                                            };
                                            if (Intrinsics.areEqual(key, c11ra.getName())) {
                                                value = c11ra.getValue().LIZ();
                                            } else {
                                                C192184100l c192184100l = C192184100l.LIZ;
                                                if (Intrinsics.areEqual(key, c192184100l.getName())) {
                                                    value = c192184100l.getValue();
                                                } else {
                                                    C1921210zzA c1921210zzA = new SettingKey<Integer>() { // from class: X.0zzA
                                                    };
                                                    if (Intrinsics.areEqual(key, c1921210zzA.getName())) {
                                                        value = c1921210zzA.getValue();
                                                    }
                                                    return value;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (value != null) {
            put(key, value);
        }
        return value;
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, obj2);
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || obj2 == null) {
            return false;
        }
        return remove((String) obj, obj2);
    }
}
