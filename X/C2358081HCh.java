package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358081HCh {
    public static final C2358081HCh LIZ = new C2358081HCh();

    public final JSONArray LIZ(List<? extends Object> list, Type type) {
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends Object> it = list.iterator();
        while (it.hasNext()) {
            Object objLIZLLL = LIZLLL(it.next(), type);
            if (objLIZLLL != null) {
                jSONArray.put(objLIZLLL);
            }
        }
        return jSONArray;
    }

    public final JSONObject LIZIZ(Type type, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object objLIZLLL = LIZLLL(entry.getValue(), type);
            if (objLIZLLL != null) {
                jSONObject.put(str, objLIZLLL);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object LIZJ(C2358101HCj c2358101HCj, Object obj) throws IllegalAccessException, IllegalArgumentException {
        C2358101HCj c2358101HCj2 = c2358101HCj.LIZIZ;
        if (c2358101HCj2 != null) {
            ArrayList arrayList = new ArrayList();
            while (c2358101HCj2 != null && c2358101HCj2.LIZIZ != null) {
                Field field = ((C2358171HCq) c2358101HCj2.LIZ).LIZIZ.LIZ;
                if (field != null) {
                    arrayList.add(field);
                }
                c2358101HCj2 = c2358101HCj2.LIZIZ;
            }
            Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(arrayList).iterator();
            while (it.hasNext()) {
                obj = ((Field) it.next()).get(obj);
                if (obj == null) {
                    return null;
                }
            }
            Field field2 = ((C2358171HCq) c2358101HCj.LIZ).LIZIZ.LIZ;
            if (field2 == null) {
                return null;
            }
            return field2.get(obj);
        }
        return obj;
    }

    public final Object LIZLLL(Object obj, Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!C02K4.LIZ(cls)) {
                return LJ(cls, obj);
            }
            return obj;
        }
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "type.actualTypeArguments");
            Type subType = (Type) ArraysKt___ArraysKt.last(actualTypeArguments);
            if (obj instanceof List) {
                if (obj != null) {
                    Intrinsics.checkNotNullExpressionValue(subType, "subType");
                    return LIZ((List) obj, subType);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            }
            if (obj instanceof Map) {
                if (obj != null) {
                    Intrinsics.checkNotNullExpressionValue(subType, "subType");
                    return LIZIZ(subType, (Map) obj);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LJ(Class clazz, Object obj) throws IllegalAccessException, JSONException, IllegalArgumentException {
        JSONObject jSONObject;
        String strValue;
        JSONObject jSONObjectLIZIZ;
        JSONArray jSONArrayLIZ;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C2358101HCj c2358101HCjLIZ = C2358111HCk.LIZ(clazz);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c2358101HCjLIZ, new JSONObject()));
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(c2358101HCjLIZ);
        while (!arrayDeque.isEmpty()) {
            int size = arrayDeque.size();
            for (int i = 0; i < size; i++) {
                C2358101HCj c2358101HCj = (C2358101HCj) arrayDeque.removeFirst();
                Iterator it = c2358101HCj.LIZJ.iterator();
                while (it.hasNext()) {
                    arrayDeque.addLast(it.next());
                }
                Object obj2 = c2358101HCj.LIZIZ;
                if (obj2 == null) {
                    jSONObject = null;
                } else {
                    jSONObject = (JSONObject) mapMutableMapOf.get(obj2);
                }
                Serialized serialized = ((C2358171HCq) c2358101HCj.LIZ).LIZ;
                if (serialized != null) {
                    strValue = serialized.value();
                } else {
                    strValue = null;
                }
                AbstractC2358151HCo abstractC2358151HCo = ((C2358171HCq) c2358101HCj.LIZ).LIZIZ;
                boolean z = abstractC2358151HCo instanceof C2358121HCl;
                C2358081HCh c2358081HCh = LIZ;
                if (z) {
                    Object objLIZJ = LIZJ(c2358101HCj, obj);
                    if (jSONObject != null && objLIZJ != null && strValue != null) {
                        jSONObject.put(strValue, objLIZJ);
                    }
                } else if (abstractC2358151HCo instanceof C2358131HCm) {
                    Object jSONObject2 = mapMutableMapOf.get(c2358101HCj);
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                        mapMutableMapOf.put(c2358101HCj, jSONObject2);
                    }
                    if (jSONObject != null && strValue != null) {
                        jSONObject.put(strValue, jSONObject2);
                    }
                } else if (abstractC2358151HCo instanceof C2358141HCn) {
                    Object objLIZJ2 = LIZJ(c2358101HCj, obj);
                    if (!(objLIZJ2 instanceof List)) {
                        objLIZJ2 = null;
                    }
                    List<? extends Object> list = (List) objLIZJ2;
                    if (list != null && (jSONArrayLIZ = c2358081HCh.LIZ(list, ((C2358141HCn) abstractC2358151HCo).LIZIZ)) != null && jSONObject != null && strValue != null) {
                        jSONObject.put(strValue, jSONArrayLIZ);
                    }
                } else if (abstractC2358151HCo instanceof C2358161HCp) {
                    Object objLIZJ3 = LIZJ(c2358101HCj, obj);
                    if (!(objLIZJ3 instanceof Map)) {
                        objLIZJ3 = null;
                    }
                    Map map = (Map) objLIZJ3;
                    if (map != null && (jSONObjectLIZIZ = c2358081HCh.LIZIZ(((C2358161HCp) abstractC2358151HCo).LIZIZ, map)) != null && jSONObject != null && strValue != null) {
                        jSONObject.put(strValue, jSONObjectLIZIZ);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        Object obj3 = mapMutableMapOf.get(c2358101HCjLIZ);
        if (obj3 != null) {
            return (JSONObject) obj3;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }
}
