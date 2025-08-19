package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.17aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21095817aD {
    public static final List<InterfaceC21095917aE<?>> LIZ = new ArrayList();
    public static final Map<KClass<?>, InterfaceC21095917aE<?>> LIZIZ = new LinkedHashMap();
    public static final Map<KClass<?>, Type> LIZJ = new LinkedHashMap();

    public static void LIZJ(InterfaceC21095917aE adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        ((ArrayList) LIZ).add(adapter);
    }

    public static InterfaceC21095917aE LIZIZ(KClass kClass) {
        Object next;
        InterfaceC21095917aE interfaceC21095917aE = (InterfaceC21095917aE) ((LinkedHashMap) LIZIZ).get(kClass);
        if (interfaceC21095917aE != null) {
            return interfaceC21095917aE;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC21095917aE) next).LIZIZ(kClass)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC21095917aE<?> interfaceC21095917aE2 = (InterfaceC21095917aE) next;
        if (interfaceC21095917aE2 == null) {
            return null;
        }
        LIZIZ.put(kClass, interfaceC21095917aE2);
        return interfaceC21095917aE2;
    }

    public static JsonObject LJ(Object obj) {
        JsonObject jsonObjectLIZJ;
        Intrinsics.checkNotNullParameter(obj, "obj");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(obj.getClass());
        InterfaceC21095917aE interfaceC21095917aELIZIZ = LIZIZ(orCreateKotlinClass);
        if (interfaceC21095917aELIZIZ != null && (jsonObjectLIZJ = interfaceC21095917aELIZIZ.LIZJ(obj, new C21095717aC(orCreateKotlinClass))) != null) {
            return jsonObjectLIZJ;
        }
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C21095217a7.LIZ, obj);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
        JsonObject asJsonObject = jsonTree.getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "toJsonTree(obj).getAsJsonObject()");
        return asJsonObject;
    }

    public static byte[] LJFF(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        InterfaceC21095917aE interfaceC21095917aELIZIZ = LIZIZ(Reflection.getOrCreateKotlinClass(obj.getClass()));
        if (interfaceC21095917aELIZIZ != null && interfaceC21095917aELIZIZ.LIZ()) {
            C21137017gr c21137017gr = new C21137017gr();
            C1643250skq c1643250skq = new C1643250skq(true);
            LIZLLL(c1643250skq, obj, interfaceC21095917aELIZIZ);
            c1643250skq.LIZ(-1).LIZ(c21137017gr);
            return c21137017gr.LIZ.readByteArray();
        }
        return null;
    }

    public static C1643250skq LIZLLL(C1643250skq c1643250skq, Object obj, InterfaceC21095917aE interfaceC21095917aE) {
        interfaceC21095917aE.LJ(c1643250skq, obj, new C21095717aC(Reflection.getOrCreateKotlinClass(obj.getClass())));
        return c1643250skq;
    }

    public static Object LIZ(JsonObject jsonObject, KClass type, Type type2) {
        Object objLIZLLL;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type2 != null) {
            LIZJ.put(type, type2);
        }
        InterfaceC21095917aE interfaceC21095917aELIZIZ = LIZIZ(type);
        if (interfaceC21095917aELIZIZ == null || (objLIZLLL = interfaceC21095917aELIZIZ.LIZLLL(type, jsonObject, new C21095717aC(type))) == null) {
            Object objFromJson = GsonProtectorUtils.fromJson(Json.getGson(), (JsonElement) jsonObject, (Class<Object>) JvmClassMappingKt.getJavaClass(type));
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(jsonObject, kClass.java)");
            return objFromJson;
        }
        return objLIZLLL;
    }
}
