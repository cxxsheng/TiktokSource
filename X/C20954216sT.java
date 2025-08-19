package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20954216sT {
    public static final C171K LIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (C171K) GsonProtectorUtils.fromJson(Json.getGson(), data, TypesJVMKt.getJavaType(Reflection.typeOf(C171K.class)));
    }
}
