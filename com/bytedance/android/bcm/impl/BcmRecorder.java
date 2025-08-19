package com.bytedance.android.bcm.impl;

import X.C14W9;
import X.C2304051F0m;
import X.InterfaceC2303191Eyo;
import X.InterfaceC2303751Ezi;
import X.InterfaceC2303841Ezr;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmRecorder implements InterfaceC2303191Eyo, InterfaceC2303751Ezi, InterfaceC2303841Ezr {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, BcmParams> LIZIZ;
    public static final Map<String, C14W9> LIZJ;
    public static final C2304051F0m LIZLLL;
    public static final BcmRecorder LJ = new BcmRecorder();

    static {
        C2304051F0m c2304051F0m;
        LinkedHashMap<String, C14W9> linkedHashMap = new LinkedHashMap<String, C14W9>() { // from class: com.bytedance.android.bcm.impl.BcmRecorder$contentMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, C14W9>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<C14W9> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(C14W9 c14w9) {
                return super.containsValue((Object) c14w9);
            }

            public /* bridge */ C14W9 get(String str) {
                return (C14W9) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof C14W9) {
                    return containsValue((C14W9) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ C14W9 remove(String str) {
                return (C14W9) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, C14W9> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LIZJ()) {
                    boolean z = BcmRecorder.LIZ;
                    if (!BcmRecorder.LIZ) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1034, String.valueOf(btmSetting.LIZIZ().LIZLLL().LIZJ()), null, null, false, 28, null);
                        BcmRecorder.LIZ = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ C14W9 getOrDefault(String str, C14W9 c14w9) {
                return (C14W9) super.getOrDefault((Object) str, (String) c14w9);
            }

            public /* bridge */ boolean remove(String str, C14W9 c14w9) {
                return super.remove((Object) str, (Object) c14w9);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (C14W9) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof C14W9)) {
                    return remove((String) obj, (C14W9) obj2);
                }
                return false;
            }
        };
        LIZIZ = new ConcurrentHashMap<>();
        LIZJ = Collections.synchronizedMap(linkedHashMap);
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            c2304051F0m = new C2304051F0m(app2, "bcm_cache");
        } else {
            c2304051F0m = null;
        }
        LIZLLL = c2304051F0m;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bcmMap", LIZJ.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmRecorder", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…g())\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static C14W9 LJ(String str) {
        return LIZJ.get(str);
    }

    public static void LJFF(String str, C14W9 c14w9) {
        if (str != null && str.length() != 0) {
            Map<String, C14W9> synchronizedMap = LIZJ;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            synchronizedMap.put(str, c14w9);
        }
    }

    @Override // X.InterfaceC2303841Ezr
    public final void LIZIZ(BcmParams bcmParams, String str) {
        if (bcmParams != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ecom_entrance", bcmParams);
            LJFF(str, new C14W9(null, linkedHashMap));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2303751Ezi
    public final void LIZJ(BtmItem btmItem, String str) {
        Object obj = btmItem.getContent().get(MiPushMessage.KEY_DESC);
        if ((obj instanceof BcmParams) && obj != null) {
            LIZIZ.put(str, obj);
        }
    }

    @Override // X.InterfaceC2303841Ezr
    public final void LIZ(String str, String str2) {
        LinkedHashMap linkedHashMap;
        C14W9 c14w9LJ = LJ(str);
        if (c14w9LJ != null) {
            Map<String, ? extends BcmParams> map = c14w9LJ.LIZ;
            Map<String, ? extends BcmParams> map2 = c14w9LJ.LIZIZ;
            LinkedHashMap linkedHashMap2 = null;
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ? extends BcmParams> entry : map.entrySet()) {
                    String key = entry.getKey();
                    BcmParams value = entry.getValue();
                    BcmParams bcmParams = new BcmParams();
                    bcmParams.merge(value);
                    linkedHashMap.put(key, bcmParams);
                }
            } else {
                linkedHashMap = null;
            }
            if (map2 != null) {
                linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, ? extends BcmParams> entry2 : map2.entrySet()) {
                    String key2 = entry2.getKey();
                    BcmParams value2 = entry2.getValue();
                    BcmParams bcmParams2 = new BcmParams();
                    bcmParams2.merge(value2);
                    linkedHashMap2.put(key2, bcmParams2);
                }
            }
            LJFF(str2, new C14W9(linkedHashMap, linkedHashMap2));
        }
    }

    @Override // X.InterfaceC2303191Eyo
    public final void LIZLLL(String str, String str2, Map map, JSONObject jSONObject) {
        BcmParams bcmParams;
        JSONObject jSONObject2;
        if ((jSONObject == null || !jSONObject.has("bcm_description")) && (bcmParams = LIZIZ.get(str2)) != null && (jSONObject2 = bcmParams.toJSONObject()) != null) {
            map.put("bcm_description", jSONObject2);
        }
    }
}
