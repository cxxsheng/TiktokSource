package com.bytedance.android.btm.impl.chain;

import X.C2304051F0m;
import X.InterfaceC2303041EyZ;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.provider.BcmDefaultConfigProvider;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getChainRecordCallback$1;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.provider.BtmConfigFromOthersProvider;
import com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmChainRecorder {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(1));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(116));
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public final Map<String, Long> LJII;
    public InterfaceC2303041EyZ LJIIIIZZ;

    public final C2304051F0m LIZLLL() {
        return (C2304051F0m) this.LIZIZ.getValue();
    }

    public BtmChainRecorder() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>() { // from class: com.bytedance.android.btm.impl.chain.BtmChainRecorder$btmMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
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
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(String str) {
                return (String) super.get((Object) str);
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
                if (obj instanceof String) {
                    return containsValue((String) obj);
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

            public /* bridge */ String remove(String str) {
                return (String) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LIZLLL()) {
                    if (!this.this$0.LIZJ) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1006, String.valueOf(btmSetting.LIZIZ().LIZLLL().LIZLLL()), null, null, false, 28, null);
                        this.this$0.LIZJ = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ String getOrDefault(String str, String str2) {
                return (String) super.getOrDefault((Object) str, str2);
            }

            public /* bridge */ boolean remove(String str, String str2) {
                return super.remove((Object) str, (Object) str2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (String) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return remove((String) obj, (String) obj2);
                }
                return false;
            }
        };
        LinkedHashMap<String, String> linkedHashMap2 = new LinkedHashMap<String, String>() { // from class: com.bytedance.android.btm.impl.chain.BtmChainRecorder$eventBtmMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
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
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(String str) {
                return (String) super.get((Object) str);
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
                if (obj instanceof String) {
                    return containsValue((String) obj);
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

            public /* bridge */ String remove(String str) {
                return (String) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LJIIJJI()) {
                    if (!this.this$0.LIZLLL) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1033, String.valueOf(btmSetting.LIZIZ().LIZLLL().LJIIJJI()), null, null, false, 28, null);
                        this.this$0.LIZLLL = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ String getOrDefault(String str, String str2) {
                return (String) super.getOrDefault((Object) str, str2);
            }

            public /* bridge */ boolean remove(String str, String str2) {
                return super.remove((Object) str, (Object) str2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (String) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return remove((String) obj, (String) obj2);
                }
                return false;
            }
        };
        LinkedHashMap<String, Long> linkedHashMap3 = new LinkedHashMap<String, Long>() { // from class: com.bytedance.android.btm.impl.chain.BtmChainRecorder$showIdDurationMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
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
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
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
                if (obj instanceof Long) {
                    return containsValue((Long) obj);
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

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LJ()) {
                    if (!this.this$0.LJ) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1037, String.valueOf(btmSetting.LIZIZ().LIZLLL().LJ()), null, null, false, 28, null);
                        this.this$0.LJ = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (Long) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof Long)) {
                    return remove((String) obj, (Long) obj2);
                }
                return false;
            }
        };
        this.LJFF = Collections.synchronizedMap(linkedHashMap);
        this.LJI = Collections.synchronizedMap(linkedHashMap2);
        this.LJII = Collections.synchronizedMap(linkedHashMap3);
    }

    public final InterfaceC2303041EyZ LIZIZ() {
        BcmConfigForBtmImpl$getChainRecordCallback$1 bcmConfigForBtmImpl$getChainRecordCallback$1LJFF;
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        if (this.LJIIIIZZ == null) {
            Lazy lazy = BtmConfigFromOthersProvider.LIZ;
            if (!BcmDefaultConfigProvider.LIZ() || BtmSetting.LIZLLL.LIZIZ().LIZ() != 1 || (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) == null || (bcmConfigForBtmImpl$getChainRecordCallback$1LJFF = iBtmConfigFromBcmLIZ.LJFF()) == null) {
                bcmConfigForBtmImpl$getChainRecordCallback$1LJFF = null;
            }
            this.LJIIIIZZ = bcmConfigForBtmImpl$getChainRecordCallback$1LJFF;
        }
        return this.LJIIIIZZ;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btmMap", this.LJFF.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.cha5.BtmChainRecorder", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…g())\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String LIZJ(String str) {
        if (str == null) {
            return null;
        }
        String str2 = this.LJFF.get(str);
        if (str2 == null) {
            return this.LJI.get(str);
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Type inference failed for: r4v41, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZ(int r23, java.lang.String r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.chain.BtmChainRecorder.LIZ(int, java.lang.String):org.json.JSONObject");
    }

    public final void LJ(String str, String str2, boolean z) {
        if (str != null && str2 != null) {
            if (z && BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJI() == 1) {
                Map<String, String> synchronizedEventMap = this.LJI;
                Intrinsics.checkExpressionValueIsNotNull(synchronizedEventMap, "synchronizedEventMap");
                synchronizedEventMap.put(str, str2);
            } else {
                Map<String, String> synchronizedMap = this.LJFF;
                Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
                synchronizedMap.put(str, str2);
            }
        }
    }
}
