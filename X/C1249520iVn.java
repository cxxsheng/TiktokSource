package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249520iVn implements C0IVE {
    public static final C1249520iVn LIZIZ = new C1249520iVn();
    public static final Type LIZ = new TypeToken<Map<String, ? extends String>>() { // from class: X.0iVs
    }.getType();

    @Override // X.C0IVE
    public final Map<String, String> decode(String str) {
        if (str == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        Object objFromJson = GsonProtectorUtils.fromJson(TMInjection.LIZ(), str, LIZ);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "TMInjection.gson.fromJson(content, type)");
        return (Map) objFromJson;
    }
}
