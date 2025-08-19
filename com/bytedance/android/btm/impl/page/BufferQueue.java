package com.bytedance.android.btm.impl.page;

import X.C20308514Rs;
import X.C2303321Ez1;
import X.C2303921Ezz;
import X.C2304101F0r;
import X.InterfaceC2303041EyZ;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmIdNode;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS43S2000000_19;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BufferQueue {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final LinkedBlockingQueue<BufferBtm> LJII;
    public static BufferBtm LJIIIIZZ;
    public static final WeakHashMap<BufferBtm, BtmIdNode> LJIIIZ;
    public static final Map<String, BufferBtm> LJIIJ;
    public static final Map<String, BufferBtm> LJIIJJI;
    public static final Map<String, Pair<String, String>> LJIIL;
    public static final Map<BufferBtm, BufferBtm> LJIILIIL;
    public static final Map<BufferBtm, BufferBtm> LJIILJJIL;
    public static final Map<BufferBtm, String> LJIILL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BufferQueue_");
        sb.append("addBufferBtm");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BufferQueue_");
        sb2.append("addBufferPageBtm");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BufferQueue_");
        sb3.append("peekPreFromBuffer");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BufferQueue_");
        sb4.append("pollPreFromBuffer");
        LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BufferQueue_");
        sb5.append("getSourceBtmForPageBuffer");
        LJ = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("BufferQueue_");
        sb6.append("updateBufferPageBtm");
        LJFF = StringBuilderCache.release(sb6);
        LJI = "key_page_buffer";
        LJII = new LinkedBlockingQueue<>();
        LJIIIZ = new WeakHashMap<>();
        LJIIJ = Collections.synchronizedMap(new LinkedHashMap<String, BufferBtm>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$sourceBtmTokenBufferBtmMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, BufferBtm>> entrySet() {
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
            public final /* bridge */ Collection<BufferBtm> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(BufferBtm bufferBtm) {
                return super.containsValue((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm get(String str) {
                return (BufferBtm) super.get((Object) str);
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
                if (obj instanceof BufferBtm) {
                    return containsValue((BufferBtm) obj);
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

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, BufferBtm> entry) {
                if (size() >= 100) {
                    return true;
                }
                return false;
            }

            public /* bridge */ BufferBtm remove(String str) {
                return (BufferBtm) super.remove((Object) str);
            }

            public /* bridge */ BufferBtm getOrDefault(String str, BufferBtm bufferBtm) {
                return (BufferBtm) super.getOrDefault((Object) str, (String) bufferBtm);
            }

            public /* bridge */ boolean remove(String str, BufferBtm bufferBtm) {
                return super.remove((Object) str, (Object) bufferBtm);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (BufferBtm) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof BufferBtm)) {
                    return remove((String) obj, (BufferBtm) obj2);
                }
                return false;
            }
        });
        LJIIJJI = Collections.synchronizedMap(new LinkedHashMap<String, BufferBtm>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$usedTokenMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, BufferBtm>> entrySet() {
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
            public final /* bridge */ Collection<BufferBtm> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(BufferBtm bufferBtm) {
                return super.containsValue((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm get(String str) {
                return (BufferBtm) super.get((Object) str);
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
                if (obj instanceof BufferBtm) {
                    return containsValue((BufferBtm) obj);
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

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, BufferBtm> entry) {
                if (size() >= 100) {
                    return true;
                }
                return false;
            }

            public /* bridge */ BufferBtm remove(String str) {
                return (BufferBtm) super.remove((Object) str);
            }

            public /* bridge */ BufferBtm getOrDefault(String str, BufferBtm bufferBtm) {
                return (BufferBtm) super.getOrDefault((Object) str, (String) bufferBtm);
            }

            public /* bridge */ boolean remove(String str, BufferBtm bufferBtm) {
                return super.remove((Object) str, (Object) bufferBtm);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (BufferBtm) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof BufferBtm)) {
                    return remove((String) obj, (BufferBtm) obj2);
                }
                return false;
            }
        });
        LJIIL = Collections.synchronizedMap(new LinkedHashMap<String, Pair<? extends String, ? extends String>>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$usedTokenRelatedInfoMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Pair<String, String>>> entrySet() {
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
            public final /* bridge */ Collection<Pair<String, String>> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Pair pair) {
                return super.containsValue((Object) pair);
            }

            public /* bridge */ Pair get(String str) {
                return (Pair) super.get((Object) str);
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
                if (obj instanceof Pair) {
                    return containsValue((Pair) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Pair<String, String> get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Pair<String, String> remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Pair<? extends String, ? extends String>> entry) {
                if (size() >= 100) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Pair remove(String str) {
                return (Pair) super.remove((Object) str);
            }

            public /* bridge */ Pair getOrDefault(String str, Pair pair) {
                return (Pair) super.getOrDefault((Object) str, (String) pair);
            }

            public /* bridge */ boolean remove(String str, Pair pair) {
                return super.remove((Object) str, (Object) pair);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (Pair) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof Pair)) {
                    return remove((String) obj, (Pair) obj2);
                }
                return false;
            }
        });
        Map<BufferBtm, BufferBtm> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<BufferBtm, BufferBtm>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$tokenBuffer2QueueBufferMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<BufferBtm, BufferBtm>> entrySet() {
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
            public final /* bridge */ Set<BufferBtm> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<BufferBtm> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(BufferBtm bufferBtm) {
                return super.containsKey((Object) bufferBtm);
            }

            public /* bridge */ boolean containsValue(BufferBtm bufferBtm) {
                return super.containsValue((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm get(BufferBtm bufferBtm) {
                return (BufferBtm) super.get((Object) bufferBtm);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof BufferBtm) {
                    return containsKey((BufferBtm) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof BufferBtm) {
                    return containsValue((BufferBtm) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof BufferBtm) {
                    return get((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof BufferBtm) {
                    return remove((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<BufferBtm, BufferBtm> entry) {
                if (size() >= 5) {
                    return true;
                }
                return false;
            }

            public /* bridge */ BufferBtm remove(BufferBtm bufferBtm) {
                return (BufferBtm) super.remove((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm getOrDefault(BufferBtm bufferBtm, BufferBtm bufferBtm2) {
                return (BufferBtm) super.getOrDefault((Object) bufferBtm, bufferBtm2);
            }

            public /* bridge */ boolean remove(BufferBtm bufferBtm, BufferBtm bufferBtm2) {
                return super.remove((Object) bufferBtm, (Object) bufferBtm2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof BufferBtm) {
                    return getOrDefault((BufferBtm) obj, (BufferBtm) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof BufferBtm) && (obj2 instanceof BufferBtm)) {
                    return remove((BufferBtm) obj, (BufferBtm) obj2);
                }
                return false;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap, "Collections.synchronized…kenBuffer2QueueBufferMap)");
        LJIILIIL = mapSynchronizedMap;
        Map<BufferBtm, BufferBtm> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap<BufferBtm, BufferBtm>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$queueBuffer2TokenBufferMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<BufferBtm, BufferBtm>> entrySet() {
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
            public final /* bridge */ Set<BufferBtm> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<BufferBtm> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(BufferBtm bufferBtm) {
                return super.containsKey((Object) bufferBtm);
            }

            public /* bridge */ boolean containsValue(BufferBtm bufferBtm) {
                return super.containsValue((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm get(BufferBtm bufferBtm) {
                return (BufferBtm) super.get((Object) bufferBtm);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof BufferBtm) {
                    return containsKey((BufferBtm) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof BufferBtm) {
                    return containsValue((BufferBtm) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof BufferBtm) {
                    return get((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof BufferBtm) {
                    return remove((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<BufferBtm, BufferBtm> entry) {
                if (size() >= 5) {
                    return true;
                }
                return false;
            }

            public /* bridge */ BufferBtm remove(BufferBtm bufferBtm) {
                return (BufferBtm) super.remove((Object) bufferBtm);
            }

            public /* bridge */ BufferBtm getOrDefault(BufferBtm bufferBtm, BufferBtm bufferBtm2) {
                return (BufferBtm) super.getOrDefault((Object) bufferBtm, bufferBtm2);
            }

            public /* bridge */ boolean remove(BufferBtm bufferBtm, BufferBtm bufferBtm2) {
                return super.remove((Object) bufferBtm, (Object) bufferBtm2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof BufferBtm) {
                    return getOrDefault((BufferBtm) obj, (BufferBtm) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof BufferBtm) && (obj2 instanceof BufferBtm)) {
                    return remove((BufferBtm) obj, (BufferBtm) obj2);
                }
                return false;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap2, "Collections.synchronized…eueBuffer2TokenBufferMap)");
        LJIILJJIL = mapSynchronizedMap2;
        LJIILL = Collections.synchronizedMap(new LinkedHashMap<BufferBtm, String>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$lifeCycleBufferBtmUsageMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<BufferBtm, String>> entrySet() {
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
            public final /* bridge */ Set<BufferBtm> keySet() {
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

            public /* bridge */ boolean containsKey(BufferBtm bufferBtm) {
                return super.containsKey((Object) bufferBtm);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(BufferBtm bufferBtm) {
                return (String) super.get((Object) bufferBtm);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof BufferBtm) {
                    return containsKey((BufferBtm) obj);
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
                if (obj instanceof BufferBtm) {
                    return get((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof BufferBtm) {
                    return remove((BufferBtm) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<BufferBtm, String> entry) {
                if (size() >= 5) {
                    return true;
                }
                return false;
            }

            public /* bridge */ String remove(BufferBtm bufferBtm) {
                return (String) super.remove((Object) bufferBtm);
            }

            public /* bridge */ String getOrDefault(BufferBtm bufferBtm, String str) {
                return (String) super.getOrDefault((Object) bufferBtm, (BufferBtm) str);
            }

            public /* bridge */ boolean remove(BufferBtm bufferBtm, String str) {
                return super.remove((Object) bufferBtm, (Object) str);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof BufferBtm) {
                    return getOrDefault((BufferBtm) obj, (String) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof BufferBtm) && (obj2 instanceof String)) {
                    return remove((BufferBtm) obj, (String) obj2);
                }
                return false;
            }
        });
    }

    public static void LJIIJ(BufferBtm bufferBtm) {
        if (bufferBtm != null) {
            LJIIIIZZ = bufferBtm;
        }
        ALogger.INSTANCE.btmPage(LJFF, false, new ALambdaS881S0100000_50(bufferBtm, 45));
    }

    public static void LIZ(BufferBtm bufferBtm) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZLLL().LJIL() == 1) {
            LJII.clear();
        }
        LJII.add(bufferBtm);
        C2304101F0r.LJ.submitScheduledTask(new BufferQueue$addBtmQueue$1(bufferBtm), btmSetting.LIZIZ().LIZJ().LJIIIIZZ());
    }

    public static void LIZJ(String str) {
        String pageShowId;
        String str2 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(C20308514Rs.LIZ());
        BufferBtm.Companion companion = BufferBtm.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm_from_push:");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        if (pageInfoLJII == null || (pageShowId = pageInfoLJII.getPageShowId()) == null) {
            pageShowId = "";
        }
        LIZ(companion.create(str, 1, strRelease, null, null, pageShowId, 1, new ArrayList()));
    }

    public static BufferBtm LJII(PageInfo pageInfo) {
        PageInfo pageInfoCopy = pageInfo.copy();
        ALogger aLogger = ALogger.INSTANCE;
        String str = LJ;
        aLogger.btmPage(str, false, new ALambdaS854S0100000_23(pageInfoCopy, 2));
        BufferBtm bufferBtm = LJIIIIZZ;
        if (bufferBtm == null) {
            aLogger.btmPage(str, false, AFLambdaS348S0000000_50.get$arr$(131));
            return null;
        }
        Regex regex = BtmFormatUtils.LIZ;
        if (Intrinsics.areEqual(BtmFormatUtils.LJI(pageInfo.getBtmPre()), BtmFormatUtils.LJI("a0.b0.c0.d0"))) {
            if (pageInfo.isFirstPage() && (!pageInfo.isFirstResumeV2() || BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIILLIIL() != 1)) {
                aLogger.btmPage(str, false, new ALambdaS313S0300000_39(pageInfo, pageInfoCopy, bufferBtm, 0));
                return null;
            }
            return bufferBtm;
        }
        String btmPre = pageInfo.getBtmPre();
        if (btmPre != null && btmPre.length() > 0 && !pageInfo.isFirstResumeV2()) {
            aLogger.btmPage(str, false, new ALambdaS313S0300000_39(pageInfo, pageInfoCopy, bufferBtm, 1));
            return null;
        }
        aLogger.btmPage(str, false, new ALambdaS564S0200000_39(bufferBtm, pageInfoCopy, 2));
        return bufferBtm;
    }

    public static BufferBtm LJIIIIZZ(String str) {
        ALogger aLogger = ALogger.INSTANCE;
        String str2 = LIZJ;
        aLogger.btmPage(str2, false, new ALambdaS110S1000000_12(str, 0));
        LinkedBlockingQueue<BufferBtm> linkedBlockingQueue = LJII;
        if (linkedBlockingQueue.isEmpty()) {
            aLogger.btmPage(str2, false, AFLambdaS348S0000000_50.get$arr$(132));
            return null;
        }
        Iterator<BufferBtm> it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            BufferBtm next = it.next();
            if (str != null && (!next.getTargetPagesBtm().isEmpty()) && !LJFF(next, str)) {
                ALogger.INSTANCE.btmPage(LIZJ, false, new ALambdaS870S0100000_39(next, 7));
            } else {
                if (next.getStep() == 0) {
                    BtmMonitor.LJFF(BtmMonitor.LIZJ, 1018, next.toString(), null, null, true, false, null, false, null, null, 1004);
                }
                ALogger.INSTANCE.btmPage(LIZJ, false, new ALambdaS870S0100000_39(next, 8));
                return next;
            }
        }
        ALogger.INSTANCE.btmPage(LIZJ, false, AFLambdaS348S0000000_50.get$arr$(133));
        return null;
    }

    public static boolean LJFF(BufferBtm bufferBtm, String str) {
        String strLIZIZ = BtmFormatUtils.LIZIZ(str);
        if (strLIZIZ.length() == 0) {
            return false;
        }
        List<String> targetPagesBtm = bufferBtm.getTargetPagesBtm();
        if ((targetPagesBtm instanceof Collection) && targetPagesBtm.isEmpty()) {
            return false;
        }
        Iterator<T> it = targetPagesBtm.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(BtmFormatUtils.LIZIZ((String) it.next()), strLIZIZ)) {
                return true;
            }
        }
        return false;
    }

    public static BufferBtm LJIIIZ(PageInfo pageInfo, String str) {
        LinkedBlockingQueue<BufferBtm> linkedBlockingQueue;
        String btmPre;
        ALogger aLogger = ALogger.INSTANCE;
        String str2 = LIZLLL;
        aLogger.btmPage(str2, false, new ALambdaS110S1000000_12(str, 1));
        if (LJII.isEmpty()) {
            aLogger.btmPage(str2, false, AFLambdaS348S0000000_50.get$arr$(134));
            return null;
        }
        do {
            linkedBlockingQueue = LJII;
            BufferBtm bufferBtmPeek = linkedBlockingQueue.peek();
            if (bufferBtmPeek != null) {
                if (str != null && (!bufferBtmPeek.getTargetPagesBtm().isEmpty()) && !LJFF(bufferBtmPeek, str)) {
                    linkedBlockingQueue.poll();
                } else {
                    BufferBtm bufferBtmPeek2 = linkedBlockingQueue.peek();
                    if (bufferBtmPeek2 != null) {
                        BtmSetting btmSetting = BtmSetting.LIZLLL;
                        if (btmSetting.LIZIZ().LIZIZ().LJJIJIIJIL() == 1 && pageInfo != null) {
                            if (btmSetting.LIZIZ().LIZIZ().LJJIJIL() == 1 && Intrinsics.areEqual(bufferBtmPeek2.getPageId(), pageInfo.getPageId())) {
                                return null;
                            }
                            if (!pageInfo.isFirstResumeV2() && bufferBtmPeek2.getStep() > pageInfo.getStep() && pageInfo.getStep() > 0 && (btmPre = pageInfo.getBtmPre()) != null && btmPre.length() > 0) {
                                ALogger.INSTANCE.btmPage(LIZLLL, false, new ALambdaS564S0200000_39(bufferBtmPeek2, pageInfo.copy(), 3));
                                return null;
                            }
                        }
                        if (bufferBtmPeek2.getUseTimes() > 1) {
                            bufferBtmPeek2.setUseTimes(bufferBtmPeek2.getUseTimes() - 1);
                        } else {
                            linkedBlockingQueue.poll();
                        }
                        if (bufferBtmPeek2.getStep() == 0) {
                            BtmMonitor.LJFF(BtmMonitor.LIZJ, 1018, bufferBtmPeek2.toString(), null, null, true, false, null, false, null, null, 1004);
                        }
                        ALogger.INSTANCE.btmPage(LIZLLL, false, new ALambdaS870S0100000_39(bufferBtmPeek2, 9));
                        return bufferBtmPeek2;
                    }
                }
            }
            return null;
        } while (!linkedBlockingQueue.isEmpty());
        ALogger.INSTANCE.btmPage(LIZLLL, false, AFLambdaS348S0000000_50.get$arr$(135));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    public static BufferBtm LJI(final String str, final String str2, Function1 function1) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer3("SourceBtmToken:fetchBufferBtmBySourceBtmToken", false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$fetchBufferBtmBySourceBtmToken$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("source_btm_token", str);
                jSONObject.put("type", str2);
                return jSONObject;
            }
        });
        if (str != null && str.length() != 0) {
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZJ().LJJIJ().LJI() == 0) {
                function1.invoke("schema function is turn off");
                return null;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Map<String, BufferBtm> map = LJIIJ;
            ?? r0 = map.get(str);
            objectRef.element = r0;
            if (r0 != 0) {
                map.remove(str);
            } else {
                C2303921Ezz.LIZ(new ALambdaS137S1000000_50(str, 8));
                function1.invoke("Get buffer btm error by token");
            }
            if (btmSetting.LIZIZ().LIZJ().LJJIJL() == 1) {
                if (objectRef.element != 0) {
                    Map<String, BufferBtm> syncUsedTokenMap = LJIIJJI;
                    Intrinsics.checkExpressionValueIsNotNull(syncUsedTokenMap, "syncUsedTokenMap");
                    syncUsedTokenMap.put(str, BufferBtm.Companion.copy((BufferBtm) objectRef.element));
                } else {
                    function1.invoke("token has consumed repeat");
                    objectRef.element = LJIIJJI.get(str);
                }
            }
            if (objectRef.element == 0) {
                function1.invoke("get pre from sourceBtmToken fail");
                aLogger.btmLayer3("SourceBtmToken:fetchBufferBtmBySourceBtmToken", false, new ALambdaS43S2000000_19(str, str2, 0));
            } else {
                aLogger.btmLayer3("SourceBtmToken:fetchBufferBtmBySourceBtmToken", false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$fetchBufferBtmBySourceBtmToken$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("source_btm_token", str);
                        jSONObject.putOpt("btm_buffer", objectRef.element);
                        jSONObject.putOpt("type", str2);
                        return jSONObject;
                    }
                });
            }
            return (BufferBtm) objectRef.element;
        }
        function1.invoke("source_btm_token is null");
        return null;
    }

    public static BufferBtm LIZLLL(final String str, PageInfo pageInfo, final String str2, final String str3, Object obj) {
        final BufferBtm bufferBtmCreate = BufferBtm.Companion.create(str, pageInfo.getStep(), pageInfo.getPageId(), str2, str3, pageInfo.getPageShowId(), 1, new ArrayList());
        final PageInfo pageInfoCopy = pageInfo.copy();
        ALogger aLogger = ALogger.INSTANCE;
        String str4 = LIZIZ;
        aLogger.btmPage(str4, false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$addBufferPageBtm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("btm", str);
                jSONObject.put("pageInfo", pageInfoCopy);
                jSONObject.put("nodeId", str2);
                jSONObject.put("treeId", str3);
                jSONObject.put("bufferBtm", bufferBtmCreate.toString());
                return jSONObject;
            }
        });
        if ((BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJIIJI() & 1) != 0) {
            BtmIdNode btmIdNode = new BtmIdNode(null, null, null);
            pageInfo.setLatestPageBtmIdNode(btmIdNode);
            btmIdNode.setBtmId(str);
            btmIdNode.setBtmShowId(pageInfo.getPageShowId());
        }
        String str5 = BtmPageRecorder.LIZ;
        BtmPageRecorder.LJIILJJIL(pageInfo, str, false);
        LJIIIIZZ = bufferBtmCreate;
        LJIIIZ.put(bufferBtmCreate, pageInfo.getLatestPageBtmIdNode());
        pageInfo.setLatestPageBtmId(str);
        String btmPre = pageInfo.getBtmPre();
        if (btmPre != null && btmPre.length() != 0) {
            BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
            btmChainRecorderLIZJ.LJ(str, btmPre, false);
            InterfaceC2303041EyZ interfaceC2303041EyZLIZIZ = btmChainRecorderLIZJ.LIZIZ();
            if (interfaceC2303041EyZLIZIZ != null) {
                interfaceC2303041EyZLIZIZ.LIZ(str, pageInfo, null, obj);
            }
            BtmIdNode latestPageBtmIdNode = pageInfo.getLatestPageBtmIdNode();
            if (latestPageBtmIdNode != null) {
                latestPageBtmIdNode.setPreNode(pageInfo.getPreBtmIdNode());
            }
            return bufferBtmCreate;
        }
        aLogger.btmPage(str4, false, AFLambdaS348S0000000_50.get$arr$(130));
        return bufferBtmCreate;
    }

    public static void LJ(int i, String str, String str2, String str3, String str4, String str5) {
        String str6 = str3;
        Map<String, BufferBtm> syncSourceBtmTokenBufferBtmMap = LJIIJ;
        Intrinsics.checkExpressionValueIsNotNull(syncSourceBtmTokenBufferBtmMap, "syncSourceBtmTokenBufferBtmMap");
        BufferBtm.Companion companion = BufferBtm.Companion;
        if (str6 == null) {
            str6 = "";
        }
        syncSourceBtmTokenBufferBtmMap.put(str, companion.create(str, i, str2, str4, str5, str6, 1, new ArrayList()));
    }

    public static void LIZIZ(final String str, final int i, final List list, PageInfo pageInfo, final String str2, final String str3, boolean z, BcmParams bcmParams, Object obj) {
        BcmParams bcmParams2 = bcmParams;
        BufferBtm.Companion companion = BufferBtm.Companion;
        final BufferBtm bufferBtmCreate = companion.create(str, pageInfo.getStep(), pageInfo.getPageId(), str2, str3, pageInfo.getPageShowId(), i, list);
        final PageInfo pageInfoCopy = pageInfo.copy();
        ALogger aLogger = ALogger.INSTANCE;
        String str4 = LIZ;
        aLogger.btmPage(str4, false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.impl.page.BufferQueue$addBufferBtm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("btm", str);
                jSONObject.put("useTimes", i);
                jSONObject.put("targetPages", list);
                jSONObject.put("pageInfo", pageInfoCopy);
                jSONObject.put("nodeId", str2);
                jSONObject.put("treeId", str3);
                jSONObject.put("bufferBtm", bufferBtmCreate.toString());
                return jSONObject;
            }
        });
        LIZ(bufferBtmCreate);
        if (z) {
            BufferBtm bufferBtmCopy = companion.copy(bufferBtmCreate);
            Map<String, BufferBtm> syncSourceBtmTokenBufferBtmMap = LJIIJ;
            Intrinsics.checkExpressionValueIsNotNull(syncSourceBtmTokenBufferBtmMap, "syncSourceBtmTokenBufferBtmMap");
            syncSourceBtmTokenBufferBtmMap.put(str, bufferBtmCopy);
            if (!BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIIZZ().contains(2312)) {
                LJIILIIL.put(bufferBtmCopy, bufferBtmCreate);
                LJIILJJIL.put(bufferBtmCreate, bufferBtmCopy);
            }
            C2303921Ezz.LIZ(new ALambdaS174S1200000_50(str, bufferBtmCreate, pageInfo, 7));
        }
        LJIIIZ.put(bufferBtmCreate, pageInfo.getLatestBtmIdNode());
        String btmPre = pageInfo.getBtmPre();
        pageInfo.setLatestBtmId(str);
        if (btmPre != null && btmPre.length() != 0) {
            BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
            btmChainRecorderLIZJ.LJ(str, btmPre, false);
            InterfaceC2303041EyZ interfaceC2303041EyZLIZIZ = btmChainRecorderLIZJ.LIZIZ();
            if (interfaceC2303041EyZLIZIZ != null) {
                if (!z) {
                    bcmParams2 = null;
                }
                interfaceC2303041EyZLIZIZ.LIZ(str, pageInfo, bcmParams2, obj);
            }
            BtmIdNode latestBtmIdNode = pageInfo.getLatestBtmIdNode();
            if (latestBtmIdNode != null) {
                latestBtmIdNode.setPreNode(pageInfo.getPreBtmIdNode());
                return;
            }
            return;
        }
        aLogger.btmPage(str4, false, AFLambdaS348S0000000_50.get$arr$(129));
    }
}
