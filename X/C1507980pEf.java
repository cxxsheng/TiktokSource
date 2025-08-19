package X;

import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0pEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507980pEf {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Object obj) throws IllegalInputParamException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj == null) {
            throw new IllegalInputParamException("the key is null");
        }
        throw new IllegalInputParamException("the key is not a number");
    }

    public static Object LIZLLL(Class cls, C1507970pEe c1507970pEe) {
        if (Intrinsics.areEqual(cls, Number.class)) {
            int i = C1508250pF6.LIZ[c1507970pEe.LJI.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Integer.valueOf(c1507970pEe.LJI.LIZLLL);
                    }
                    return Integer.valueOf(c1507970pEe.LJI.LIZLLL);
                }
                return Long.valueOf(c1507970pEe.LJI.LJFF);
            }
            return Double.valueOf(c1507970pEe.LJI.LIZIZ);
        }
        if (!Intrinsics.areEqual(cls, Boolean.TYPE) && !Intrinsics.areEqual(cls, Boolean.class)) {
            return c1507970pEe.LJI.LIZJ;
        }
        return Boolean.valueOf(c1507970pEe.LJI.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0075 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1507870pEU LJ(X.C1507870pEU r9, java.util.HashMap r10) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507980pEf.LJ(X.0pEU, java.util.HashMap):X.0pEU");
    }

    public static Object LJFF(final Class cls, final HashMap map, final C1506130pBg c1506130pBg) {
        final C1507870pEU c1507870pEULJ;
        if (cls == null || (c1507870pEULJ = LJ(c1506130pBg.LJ.get(cls), map)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pEN
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                String str;
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return new JSONObject(C1507980pEf.LIZJ(map, c1506130pBg.LJ.get(cls), c1506130pBg));
                }
                C1507970pEe c1507970pEe = c1507870pEULJ.LIZ.get(method);
                HashMap<String, Object> map2 = map;
                if (c1507970pEe != null) {
                    str = c1507970pEe.LIZIZ;
                } else {
                    str = null;
                }
                return C1507980pEf.LIZ(map2.get(str), c1507970pEe, c1506130pBg);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(java.lang.Object r7, X.C1507970pEe r8, X.C1506130pBg r9) {
        /*
            boolean r0 = r7 instanceof java.util.Map
            r6 = 0
            if (r0 == 0) goto L92
            if (r8 == 0) goto L8f
            kotlin.reflect.KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r1 = r8.LIZJ
        L9:
            java.lang.Class<X.01bB> r0 = X.C405801bB.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L92
            r0 = 1
        L16:
            java.lang.String r5 = "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap"
            if (r0 == 0) goto L37
            if (r8 == 0) goto L24
            kotlin.reflect.KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r0 = r8.LIZJ
            if (r0 == 0) goto L24
            java.lang.Class r6 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r5)
            com.lynx.react.bridge.ReadableMap r7 = (com.lynx.react.bridge.ReadableMap) r7
            java.util.HashMap r1 = r7.toHashMap()
            java.lang.String r0 = "value as ReadableMap).toHashMap()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r4 = LJFF(r6, r1, r9)
        L36:
            return r4
        L37:
            boolean r0 = r7 instanceof java.util.List
            if (r0 == 0) goto L94
            if (r8 == 0) goto L8d
            kotlin.reflect.KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r1 = r8.LIZJ
        L3f:
            java.lang.Class<X.01bB> r0 = X.C405801bB.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L94
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            java.util.List r7 = (java.util.List) r7
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r7.iterator()
        L61:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r1 = r3.next()
            if (r8 == 0) goto L8b
            kotlin.reflect.KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r0 = r8.LIZJ
            if (r0 == 0) goto L8b
            java.lang.Class r2 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
        L75:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r5)
            com.lynx.react.bridge.ReadableMap r1 = (com.lynx.react.bridge.ReadableMap) r1
            java.util.HashMap r1 = r1.toHashMap()
            java.lang.String r0 = "it as ReadableMap).toHashMap()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = LJFF(r2, r1, r9)
            r4.add(r0)
            goto L61
        L8b:
            r2 = r6
            goto L75
        L8d:
            r1 = r6
            goto L3f
        L8f:
            r1 = r6
            goto L9
        L92:
            r0 = 0
            goto L16
        L94:
            com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils r0 = com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils.INSTANCE
            r0.getClass()
            java.lang.Object r4 = com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils.LJIIIZ(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507980pEf.LIZ(java.lang.Object, X.0pEe, X.0pBg):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    public static Map LIZJ(HashMap map, C1507870pEU c1507870pEU, C1506130pBg c1506130pBg) {
        ?? arrayList;
        if (c1507870pEU == null) {
            return null;
        }
        HashMap<String, C1507970pEe> map2 = c1507870pEU.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object obj = map.get(((C1507970pEe) entry.getValue()).LIZIZ);
            if (obj == null && ((C1507970pEe) entry.getValue()).LJI.LIZ != DefaultType.NONE) {
                map.put(((C1507970pEe) entry.getValue()).LIZIZ, LIZLLL(((C1507970pEe) entry.getValue()).LJII, (C1507970pEe) entry.getValue()));
            }
            if (!Intrinsics.areEqual(((C1507970pEe) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C405801bB.class)) && (obj instanceof ReadableMap)) {
                HashMap<String, Object> hashMap = ((ReadableMap) obj).toHashMap();
                Intrinsics.checkNotNullExpressionValue(hashMap, "value.toHashMap()");
                C1507870pEU c1507870pEU2 = c1506130pBg.LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507970pEe) entry.getValue()).LIZJ));
                Intrinsics.checkNotNull(c1507870pEU2);
                arrayList = LIZJ(hashMap, c1507870pEU2, c1506130pBg);
            } else if (!Intrinsics.areEqual(((C1507970pEe) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C405801bB.class)) && (obj instanceof ReadableArray)) {
                ArrayList<Object> arrayList2 = ((ReadableArray) obj).toArrayList();
                Intrinsics.checkNotNullExpressionValue(arrayList2, "value.toArrayList()");
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator<Object> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
                    HashMap<String, Object> hashMap2 = ((ReadableMap) next).toHashMap();
                    Intrinsics.checkNotNullExpressionValue(hashMap2, "v as ReadableMap).toHashMap()");
                    C1507870pEU c1507870pEU3 = c1506130pBg.LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507970pEe) entry.getValue()).LIZJ));
                    Intrinsics.checkNotNull(c1507870pEU3);
                    arrayList.add(LIZJ(hashMap2, c1507870pEU3, c1506130pBg));
                }
            } else {
                arrayList = map.get(((C1507970pEe) entry.getValue()).LIZIZ);
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }
}
