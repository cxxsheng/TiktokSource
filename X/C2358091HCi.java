package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358091HCi {
    public static final C2358091HCi LIZ = new C2358091HCi();

    public final List<?> LIZ(JSONArray jSONArray, Type type) throws JSONException {
        Object objLIZJ;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj != null && (objLIZJ = LIZJ(obj, type)) != null) {
                arrayList.add(objLIZJ);
            }
        }
        return arrayList;
    }

    public final Map LIZIZ(Type type, JSONObject jSONObject) {
        Object objLIZJ;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = jSONObject.opt(key);
            if (objOpt != null && (objLIZJ = LIZJ(objOpt, type)) != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, objLIZJ);
            }
        }
        return map;
    }

    public final Object LIZJ(Object obj, Type type) {
        if (type instanceof Class) {
            if (obj instanceof Number) {
                return C02K4.LJ((Class) type, obj);
            }
            if (!(obj instanceof JSONObject)) {
                return obj;
            }
            return LIZLLL((JSONObject) obj, (Class) type, null);
        }
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "type.actualTypeArguments");
            Type subType = (Type) ArraysKt___ArraysKt.last(actualTypeArguments);
            if (obj instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(subType, "subType");
                return LIZIZ(subType, (JSONObject) obj);
            }
            if (obj instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(subType, "subType");
                return LIZ((JSONArray) obj, subType);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object LJ(C2358101HCj c2358101HCj, JSONObject jSONObject, Class cls) {
        String strValue;
        String strValue2;
        C2358101HCj c2358101HCj2 = c2358101HCj.LIZIZ;
        if (c2358101HCj2 != null) {
            ArrayList arrayList = new ArrayList();
            while (c2358101HCj2 != null && c2358101HCj2.LIZIZ != null) {
                Serialized serialized = ((C2358171HCq) c2358101HCj2.LIZ).LIZ;
                if (serialized != null && (strValue2 = serialized.value()) != null) {
                    arrayList.add(strValue2);
                }
                c2358101HCj2 = c2358101HCj2.LIZIZ;
            }
            Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(arrayList).iterator();
            while (it.hasNext()) {
                jSONObject = jSONObject.optJSONObject((String) it.next());
                if (jSONObject == null) {
                    return null;
                }
            }
            Serialized serialized2 = ((C2358171HCq) c2358101HCj.LIZ).LIZ;
            if (serialized2 == null || (strValue = serialized2.value()) == null) {
                strValue = "";
            }
            Object objOpt = jSONObject.opt(strValue);
            if ((objOpt instanceof Number) || (objOpt instanceof String) || (objOpt instanceof Boolean) || (objOpt instanceof JSONObject)) {
                return C02K4.LJ(cls, objOpt);
            }
            return objOpt;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZLLL(org.json.JSONObject r11, java.lang.Class r12, java.lang.Object r13) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2358091HCi.LIZLLL(org.json.JSONObject, java.lang.Class, java.lang.Object):java.lang.Object");
    }
}
