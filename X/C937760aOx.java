package X;

import android.content.SharedPreferences;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0aOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937760aOx {
    public final C937780aOz LIZ = new C937780aOz();
    public final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> LJ = new ConcurrentHashMap<>();

    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C937780aOz c937780aOz = this.LIZ;
        c937780aOz.getClass();
        c937780aOz.LIZ();
        C937730aOu c937730aOu = c937780aOz.LIZIZ;
        if (c937730aOu == null) {
            return false;
        }
        c937730aOu.LJII();
        SharedPreferences sharedPreferences = c937730aOu.LIZIZ;
        if (sharedPreferences == null || !sharedPreferences.contains(key)) {
            return false;
        }
        return true;
    }

    public final void LIZJ(Map<String, ? extends Object> keyCacheMap) {
        Intrinsics.checkNotNullParameter(keyCacheMap, "keyCacheMap");
        C937730aOu c937730aOu = this.LIZ.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : keyCacheMap.entrySet()) {
            if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), "__origin_Type__", false, 2, null) && (Intrinsics.areEqual(entry.getValue(), (Object) 4) || Intrinsics.areEqual(entry.getValue(), (Object) 3))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        c937730aOu.LJ = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(ICacheManger$Operation operation, Map<String, ? extends Object> map) {
        Boolean boolValueOf;
        boolean zLJIILIIL;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(map, "map");
        C937780aOz c937780aOz = this.LIZ;
        c937780aOz.getClass();
        c937780aOz.LIZ();
        int i = C937840aP5.LIZ[operation.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                int i2 = 0;
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    C937730aOu c937730aOu = c937780aOz.LIZIZ;
                    if (c937730aOu != null) {
                        boolValueOf2 = Boolean.valueOf(c937730aOu.LJIIIIZZ((String) entry.getKey()));
                    } else {
                        boolValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                        i2++;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SP minus： 本次Test总共数据条数：");
                sb.append(map.size());
                sb.append(", minus成功条数 ");
                sb.append(i2);
                C937280aOB.LIZLLL("_MAIN", StringBuilderCache.release(sb));
                if (i2 != map.size()) {
                    return false;
                }
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i3 = 0;
        for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
            C937730aOu c937730aOu2 = c937780aOz.LIZIZ;
            if (c937730aOu2 != null) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                c937730aOu2.LJII();
                boolean z2 = C937100aNt.LIZJ.LIZIZ;
                if (value instanceof Boolean) {
                    c937730aOu2.LJIIIZ(null, str, ((Boolean) value).booleanValue());
                    if (C937100aNt.LIZJ.LIZLLL && str != null) {
                        c937730aOu2.LJIIL.put(str, value);
                    }
                    if (z2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("__origin_Type__");
                        sb2.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(4, StringBuilderCache.release(sb2), z);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("__origin_Type__");
                        sb3.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb3), 4);
                    }
                } else if (value instanceof String) {
                    c937730aOu2.LJIILIIL(null, str, (String) value);
                    if (z2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("__origin_Type__");
                        sb4.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(3, StringBuilderCache.release(sb4), z);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("__origin_Type__");
                        sb5.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb5), 3);
                    }
                } else if (value instanceof Integer) {
                    c937730aOu2.LJIIL(null, str, ((Number) value).intValue());
                    if (z2) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("__origin_Type__");
                        sb6.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(2, StringBuilderCache.release(sb6), true);
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("__origin_Type__");
                        sb7.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb7), 2);
                    }
                } else if (value instanceof Long) {
                    c937730aOu2.LJIIL(null, str, ((Number) value).longValue());
                    if (z2) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("__origin_Type__");
                        sb8.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(2, StringBuilderCache.release(sb8), true);
                    } else {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("__origin_Type__");
                        sb9.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb9), 2);
                    }
                } else if (value instanceof Float) {
                    c937730aOu2.LJIILIIL(null, str, String.valueOf(((Number) value).floatValue()));
                    if (z2) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("__origin_Type__");
                        sb10.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(3, StringBuilderCache.release(sb10), true);
                    } else {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("__origin_Type__");
                        sb11.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb11), 3);
                    }
                } else if (value instanceof LinkedTreeMap) {
                    c937730aOu2.LJIILIIL(null, str, GsonProtectorUtils.toJson(C345750DaE.LIZ, value));
                    if (z2) {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("__origin_Type__");
                        sb12.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(0, StringBuilderCache.release(sb12), true);
                    } else {
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("__origin_Type__");
                        sb13.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb13), 0);
                    }
                } else if (value instanceof ArrayList) {
                    c937730aOu2.LJIILIIL(null, str, GsonProtectorUtils.toJson(C345750DaE.LIZ, value));
                    if (z2) {
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("__origin_Type__");
                        sb14.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJJI(1, StringBuilderCache.release(sb14), true);
                    } else {
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append("__origin_Type__");
                        sb15.append(str);
                        zLJIILIIL = c937730aOu2.LJIIJ(null, StringBuilderCache.release(sb15), 1);
                    }
                } else {
                    zLJIILIIL = c937730aOu2.LJIILIIL(null, str, GsonProtectorUtils.toJson(C345750DaE.LIZ, value));
                }
                boolValueOf = Boolean.valueOf(zLJIILIIL);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                i3++;
            }
            z = true;
        }
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("SP plus：本次Test总共数据条数：");
        sb16.append(map.size());
        sb16.append(", plus成功条数 ");
        sb16.append(i3);
        C937280aOB.LIZLLL("_MAIN", StringBuilderCache.release(sb16));
        if (i3 != map.size()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.live.core.setting.v2.cache.ICacheManger$CacheType r16, com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation r17, java.util.Map<java.lang.String, ? extends java.lang.Object> r18) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937760aOx.LIZIZ(com.bytedance.android.live.core.setting.v2.cache.ICacheManger$CacheType, com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation, java.util.Map):boolean");
    }
}
