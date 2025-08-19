package com.bytedance.android.btm.impl.schema;

import X.C15C5;
import X.C1F06;
import X.C1F0C;
import X.C2304101F0r;
import android.view.View;
import com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.inner.ISchemaCallback;
import com.bytedance.android.btm.api.page.lifecycle.IBtmUnknownPageCallback;
import com.bytedance.android.btm.impl.RegisterBtmPageHelper;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.unknown.UnknownActivityLifecycleCallback;
import com.bytedance.android.btm.impl.schema.SchemaUtils;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes47.dex */
public final class SchemaUtils implements IOnHybridContainerLoadSchemaCallback {
    public static boolean LIZIZ;
    public static final SchemaUtils LJIIIZ = new SchemaUtils();
    public static final Object LIZ = new Object();
    public static int LIZJ = 20;
    public static final ConcurrentHashMap<String, List<String>> LIZLLL = new ConcurrentHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(8));
    public static final Map<String, Regex> LJFF = Collections.synchronizedMap(new LinkedHashMap<String, Regex>() { // from class: com.bytedance.android.btm.impl.schema.SchemaUtils$pattern2RegexCache$1
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, Regex>> entrySet() {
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
        public final /* bridge */ Collection<Regex> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(Regex regex) {
            return super.containsValue((Object) regex);
        }

        public /* bridge */ Regex get(String str) {
            return (Regex) super.get((Object) str);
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
            if (obj instanceof Regex) {
                return containsValue((Regex) obj);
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
        public boolean removeEldestEntry(Map.Entry<String, Regex> entry) {
            if (size() >= 2000) {
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1040, "pattern2RegexMap oversize 2000", null, null, false, 28, null);
                return true;
            }
            return false;
        }

        public /* bridge */ Regex remove(String str) {
            return (Regex) super.remove((Object) str);
        }

        public /* bridge */ Regex getOrDefault(String str, Regex regex) {
            return (Regex) super.getOrDefault((Object) str, (String) regex);
        }

        public /* bridge */ boolean remove(String str, Regex regex) {
            return super.remove((Object) str, (Object) regex);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            if (obj instanceof String) {
                return getOrDefault((String) obj, (Regex) obj2);
            }
            return obj2;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof Regex)) {
                return remove((String) obj, (Regex) obj2);
            }
            return false;
        }
    });
    public static final Map<String, String> LJI = Collections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: com.bytedance.android.btm.impl.schema.SchemaUtils$schema2PageBtmCache$1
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

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            if (size() >= 200) {
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1040, "schema2PageBtmCache oversize 200", null, null, false, 28, null);
                return true;
            }
            return false;
        }

        public /* bridge */ String remove(String str) {
            return (String) super.remove((Object) str);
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
    });
    public static final SchemaUtils$schemaNotMatchList$1 LJII = new SchemaUtils$schemaNotMatchList$1();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(175));

    public static void LIZ(C1F0C c1f0c) {
        List<String> listLIZIZ;
        ALogger.INSTANCE.btmUtils("SchemaUtils_build", false, AFLambdaS348S0000000_50.get$arr$(173));
        List<C15C5> listLIZ = c1f0c.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LIZLLL.clear();
            for (C15C5 c15c5 : c1f0c.LIZ()) {
                if (c15c5.LIZ().length() != 0 && (listLIZIZ = c15c5.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                    ConcurrentHashMap<String, List<String>> concurrentHashMap = LIZLLL;
                    String strLIZ = c15c5.LIZ();
                    List<String> listLIZIZ2 = c15c5.LIZIZ();
                    if (listLIZIZ2 == null) {
                        Intrinsics.throwNpe();
                    }
                    concurrentHashMap.put(strLIZ, listLIZIZ2);
                }
            }
            ALogger.INSTANCE.btmUtils("SchemaUtils_build", false, AFLambdaS348S0000000_50.get$arr$(174));
        }
    }

    public final synchronized void LIZIZ(String str, String str2, ISchemaCallback iSchemaCallback) {
        if (!BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJI()) {
            iSchemaCallback.call(str2);
            return;
        }
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        C1F06 c1f06 = new C1F06(str, str2, iSchemaCallback);
        c2304101F0r.getClass();
        C2304101F0r.LIZIZ(c1f06);
    }

    @Override // com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback
    public final void registerHybridContainerSchemaPageAsync(final String str, final View view, final String str2, final String str3) {
        final String name = view.getClass().getName();
        Set<IBtmUnknownPageCallback> set = UnknownActivityLifecycleCallback.a;
        UnknownActivityLifecycleCallback.LIZIZ(view, str);
        if (!BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJI()) {
            return;
        }
        ALogger.INSTANCE.btmUtils("SchemaUtils_registerHybridContainerSchemaPageAsync", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.schema.SchemaUtils.registerHybridContainerSchemaPageAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerHybridContainerSchemaPageAsync start\n");
                sb.append("schema: ");
                sb.append(str);
                sb.append('\n');
                sb.append("view: ");
                sb.append(name);
                sb.append('\n');
                sb.append("defaultPageBtm: ");
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
        });
        LIZIZ(str, str2, new ISchemaCallback() { // from class: X.1F05
            @Override // com.bytedance.android.btm.api.inner.ISchemaCallback
            public final void call(String str4) {
                Object obj = SchemaUtils.LIZ;
                if (SchemaUtils.LIZJ("getHybridContainerPageBtmBy", str4, "View", view, str, "")) {
                    String str5 = RegisterBtmPageHelper.LIZ;
                    RegisterBtmPageHelper.LIZIZ(view, str4, str3);
                }
            }
        });
    }

    public static boolean LIZJ(final String str, final String str2, final String str3, Object obj, final String str4, final String str5) {
        final String name = obj.getClass().getName();
        if (str2.length() == 0) {
            ALogger.INSTANCE.btmUtils("BTMSDK_schema_ISchemaCallback_call", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.schema.SchemaUtils$pageBtmIsNotEmpty$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str3);
                    sb.append("Failed");
                    sb.append(str5);
                    sb.append('\n');
                    sb.append("BtmIsEmpty\n");
                    sb.append("schema: ");
                    sb.append(str4);
                    sb.append('\n');
                    sb.append(str3);
                    sb.append(": ");
                    sb.append(name);
                    return StringBuilderCache.release(sb);
                }
            });
            return false;
        }
        ALogger.INSTANCE.btmUtils("BTMSDK_schema_ISchemaCallback_call", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.schema.SchemaUtils$pageBtmIsNotEmpty$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str3);
                sb.append("Success");
                sb.append(str5);
                sb.append('\n');
                sb.append("schema: ");
                sb.append(str4);
                sb.append('\n');
                sb.append("btm: ");
                sb.append(str2);
                sb.append('\n');
                sb.append(str3);
                sb.append(": ");
                sb.append(name);
                return StringBuilderCache.release(sb);
            }
        });
        return true;
    }
}
