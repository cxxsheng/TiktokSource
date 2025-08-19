package X;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21249117yw {
    @JvmStatic
    public static final <R> R LIZ(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (InterfaceC21248317yo.class.isAssignableFrom(type)) {
            return (R) C21248617yr.LIZLLL(type);
        }
        if (Intrinsics.areEqual(JsonObject.class, type)) {
            return (R) new JsonObject();
        }
        if (Intrinsics.areEqual(JsonArray.class, type)) {
            return (R) new JsonArray();
        }
        if (type.isInterface()) {
            Gson gson = C21248917yu.LIZ;
            return (R) C21248917yu.LJ(new Class[]{type}, C21249217yx.LIZ);
        }
        return (R) C21248917yu.LIZLLL(type, "{}", true);
    }
}
