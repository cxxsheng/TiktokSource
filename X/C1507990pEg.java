package X;

import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.bytedance.sdk.xbridge.cn.platform.lynx.PiperDataProxy;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0pEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507990pEg implements InterfaceC1508160pEx<ReadableMap, Object> {
    public boolean LIZ;

    @Override // X.InterfaceC1508160pEx
    public final Map LIZ(ReadableMap readableMap) {
        ReadableMap params = readableMap;
        Intrinsics.checkNotNullParameter(params, "params");
        return LynxConvertUtils.LIZLLL((JavaOnlyMap) params);
    }

    public final int LJ(Object obj) throws IllegalInputParamException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj == null) {
            throw new IllegalInputParamException("the key is null");
        }
        throw new IllegalInputParamException("the key is not a number");
    }

    public final Object LJIIIIZZ(final Class<? extends XBaseModel> cls, final HashMap<String, Object> map) {
        if (cls == null || LJII(cls, map) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pEQ
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return new JSONObject(this.a.LJFF(cls, map));
                }
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                return this.a.LIZLLL(map.get(xBridgeParamField.keyPath()), xBridgeParamField);
            }
        });
    }

    public final Object LJI(Method method, XBridgeParamField xBridgeParamField) {
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Number.class)) {
            int i = C1508260pF7.LIZ[xBridgeParamField.defaultValue().type().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Integer.valueOf(xBridgeParamField.defaultValue().intValue());
                    }
                    return Integer.valueOf(xBridgeParamField.defaultValue().intValue());
                }
                return Long.valueOf(xBridgeParamField.defaultValue().longValue());
            }
            return Double.valueOf(xBridgeParamField.defaultValue().doubleValue());
        }
        if (!Intrinsics.areEqual(returnType, Boolean.TYPE) && !Intrinsics.areEqual(returnType, Boolean.class)) {
            return xBridgeParamField.defaultValue().stringValue();
        }
        return Boolean.valueOf(xBridgeParamField.defaultValue().boolValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.Object r8, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof java.util.Map
            r6 = 0
            if (r0 == 0) goto L96
            if (r9 == 0) goto L93
            java.lang.Class r0 = r9.nestedClassType()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
        Lf:
            java.lang.Class<X.01bB> r0 = X.C405801bB.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L96
            r0 = 1
        L1c:
            java.lang.String r5 = "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap"
            if (r0 == 0) goto L39
            if (r9 == 0) goto L26
            java.lang.Class r6 = r9.nestedClassType()
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r5)
            com.lynx.react.bridge.ReadableMap r8 = (com.lynx.react.bridge.ReadableMap) r8
            java.util.HashMap r1 = r8.toHashMap()
            java.lang.String r0 = "value as ReadableMap).toHashMap()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r4 = r7.LJIIIIZZ(r6, r1)
        L38:
            return r4
        L39:
            boolean r0 = r8 instanceof java.util.List
            if (r0 == 0) goto L98
            if (r9 == 0) goto L91
            java.lang.Class r0 = r9.nestedClassType()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
        L47:
            java.lang.Class<X.01bB> r0 = X.C405801bB.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L98
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            java.util.List r8 = (java.util.List) r8
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r8.iterator()
        L69:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.next()
            if (r9 == 0) goto L8f
            java.lang.Class r2 = r9.nestedClassType()
        L79:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
            com.lynx.react.bridge.ReadableMap r0 = (com.lynx.react.bridge.ReadableMap) r0
            java.util.HashMap r1 = r0.toHashMap()
            java.lang.String r0 = "it as ReadableMap).toHashMap()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r7.LJIIIIZZ(r2, r1)
            r4.add(r0)
            goto L69
        L8f:
            r2 = r6
            goto L79
        L91:
            r1 = r6
            goto L47
        L93:
            r1 = r6
            goto Lf
        L96:
            r0 = 0
            goto L1c
        L98:
            com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils r0 = com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils.INSTANCE
            r0.getClass()
            java.lang.Object r4 = com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils.LJIIIZ(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507990pEg.LIZLLL(java.lang.Object, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    public final HashMap<String, Object> LJFF(Class<? extends XBaseModel> cls, HashMap<String, Object> map) {
        Method[] declaredMethods;
        ?? arrayList;
        HashMap map2 = null;
        map2 = null;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            ArrayList<Method> arrayList2 = new ArrayList();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null && xBridgeParamField.isGetter()) {
                    arrayList2.add(method);
                }
            }
            map2 = new HashMap();
            for (Method method2 : arrayList2) {
                XBridgeParamField xBridgeParamField2 = (XBridgeParamField) method2.getAnnotation(XBridgeParamField.class);
                Object obj = map.get(xBridgeParamField2.keyPath());
                if (obj == null && xBridgeParamField2.defaultValue().type() != DefaultType.NONE) {
                    map.put(xBridgeParamField2.keyPath(), LJI(method2, xBridgeParamField2));
                }
                String strKeyPath = xBridgeParamField2.keyPath();
                if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C405801bB.class)) && (obj instanceof ReadableMap)) {
                    Class<? extends XBaseModel> clsNestedClassType = xBridgeParamField2.nestedClassType();
                    HashMap<String, Object> hashMap = ((ReadableMap) obj).toHashMap();
                    Intrinsics.checkNotNullExpressionValue(hashMap, "value.toHashMap()");
                    arrayList = LJFF(clsNestedClassType, hashMap);
                } else if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C405801bB.class)) && (obj instanceof ReadableArray)) {
                    ArrayList<Object> arrayList3 = ((ReadableArray) obj).toArrayList();
                    Intrinsics.checkNotNullExpressionValue(arrayList3, "value.toArrayList()");
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator<Object> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Class<? extends XBaseModel> clsNestedClassType2 = xBridgeParamField2.nestedClassType();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
                        HashMap<String, Object> hashMap2 = ((ReadableMap) next).toHashMap();
                        Intrinsics.checkNotNullExpressionValue(hashMap2, "it as ReadableMap).toHashMap()");
                        arrayList.add(LJFF(clsNestedClassType2, hashMap2));
                    }
                } else {
                    arrayList = map.get(xBridgeParamField2.keyPath());
                }
                map2.put(strKeyPath, arrayList);
            }
        }
        return map2;
    }

    @Override // X.InterfaceC1508160pEx
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> transformPlatformDataToMap(ReadableMap params, Class<? extends IDLXBridgeMethod> clazz) throws IllegalInputParamException {
        XBridgeParamField second;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C1506130pBg c1506130pBg = C1507960pEd.LIZ.get(clazz);
        LinkedHashMap linkedHashMap = null;
        if (c1506130pBg != null) {
            HashMap<String, Object> hashMap = params.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "params.toHashMap()");
            C1507870pEU c1507870pEULJ = C1507980pEf.LJ(c1506130pBg.LIZJ, hashMap);
            if (c1507870pEULJ != null) {
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(hashMap.size()));
                Iterator<T> it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), C1507980pEf.LIZ(entry.getValue(), c1507870pEULJ.LIZIZ.get(entry.getKey()), c1506130pBg));
                }
            }
        } else {
            Class<? extends XBaseModel> clsLIZ = C1228130hxI.LIZ(clazz);
            if (clsLIZ == null && (clsLIZ = C1505900pBJ.LIZJ(clazz)) == null) {
                return null;
            }
            HashMap<String, Object> hashMap2 = params.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap2, "params.toHashMap()");
            HashMap<String, Pair<Method, XBridgeParamField>> mapLJII = LJII(clsLIZ, hashMap2);
            if (mapLJII != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(hashMap2.size()));
                Iterator<T> it2 = hashMap2.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    Object key = entry2.getKey();
                    Pair<Method, XBridgeParamField> pair = mapLJII.get(entry2.getKey());
                    if (pair != null) {
                        second = pair.getSecond();
                    } else {
                        second = null;
                    }
                    linkedHashMap2.put(key, LIZLLL(entry2.getValue(), second));
                }
                return linkedHashMap2;
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, kotlin.Pair<java.lang.reflect.Method, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField>> LJII(java.lang.Class<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r11, java.util.HashMap<java.lang.String, java.lang.Object> r12) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507990pEg.LJII(java.lang.Class, java.util.HashMap):java.util.HashMap");
    }

    @Override // X.InterfaceC1508160pEx
    public final Map LIZIZ(Class clazz, Object obj, String nameSpace) {
        ReadableMap params = (ReadableMap) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        return transformPlatformDataToMap(params, clazz);
    }

    @Override // X.InterfaceC1508160pEx
    public final Object LIZJ(Map<String, ? extends Object> params, Class<? extends IDLXBridgeMethod> clazz, BaseBridgeCall<ReadableMap> baseBridgeCall) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (baseBridgeCall != null) {
            i = baseBridgeCall.LJJIIZ;
            if (baseBridgeCall.LJJIJIIJI) {
                return params;
            }
        } else {
            i = 0;
        }
        Object obj = params.get("__jsb2__data__");
        if (obj != null) {
            if (this.LIZ) {
                return new PiperDataProxy((JSONObject) obj);
            }
            return LynxConvertUtils.LJFF(i, (JSONObject) obj);
        }
        if (this.LIZ) {
            return new PiperDataProxy(params);
        }
        return LynxConvertUtils.LJI(i, params);
    }
}
