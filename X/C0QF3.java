package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.Gson;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QF3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QF3 {
    public static final Map<String, List<String>> LIZ(C0AKR c0akr) {
        Intrinsics.checkNotNullParameter(c0akr, "<this>");
        String modelNames = c0akr.getModelNames();
        if (modelNames == null || modelNames.length() <= 0) {
            return null;
        }
        Gson gson = Json.getGson();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        return (Map) GsonProtectorUtils.fromJson(gson, modelNames, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class)))))));
    }
}
