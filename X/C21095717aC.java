package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.17aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21095717aC {
    public final KClass<?> LIZ;

    public C21095717aC(KClass<?> selfType) {
        Intrinsics.checkNotNullParameter(selfType, "selfType");
        this.LIZ = selfType;
    }

    public final <T> JsonObject LIZIZ(T obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(obj.getClass()), this.LIZ)) {
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C21095217a7.LIZ, obj);
            Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
            JsonObject asJsonObject = jsonTree.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "toJsonTree(obj).getAsJsonObject()");
            return asJsonObject;
        }
        return C21095817aD.LJ(obj);
    }

    public final <T> T LIZ(JsonObject jsonObject, KClass<T> type) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, this.LIZ)) {
            ((LinkedHashMap) C21095817aD.LIZJ).get(type);
            T t2 = (T) GsonProtectorUtils.fromJson(Json.getGson(), (JsonElement) jsonObject, JvmClassMappingKt.getJavaClass((KClass) type));
            Intrinsics.checkNotNullExpressionValue(t2, "gson.fromJson(jsonObject, kClass.java)");
            return t2;
        }
        return (T) C21095817aD.LIZ(jsonObject, type, (Type) ((LinkedHashMap) C21095817aD.LIZJ).get(type));
    }

    public final <T> void LIZJ(C1643250skq c1643250skq, T obj) {
        Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(obj.getClass()), this.LIZ)) {
            InterfaceC21095917aE interfaceC21095917aELIZIZ = C21095817aD.LIZIZ(Reflection.getOrCreateKotlinClass(obj.getClass()));
            if (interfaceC21095917aELIZIZ != null) {
                C21095817aD.LIZLLL(c1643250skq, obj, interfaceC21095917aELIZIZ);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("missing adapter for type: ");
            sb.append(Reflection.getOrCreateKotlinClass(obj.getClass()));
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cannot serialize type: ");
        sb2.append(this.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }
}
