package X;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0sUZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633160sUZ {
    public static final C1643090ska LIZIZ = new InterfaceC21095917aE<C1633160sUZ>() { // from class: X.0ska
        @Override // X.InterfaceC21095917aE
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC21095917aE
        public final boolean LIZIZ(KClass<?> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(C1633160sUZ.class), type);
        }

        @Override // X.InterfaceC21095917aE
        public final JsonObject LIZJ(Object obj, C21095717aC context) {
            C1633160sUZ obj2 = (C1633160sUZ) obj;
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject jsonObject = new JsonObject();
            Object objLIZ = obj2.LIZ();
            if (objLIZ != null) {
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.ByteArray");
                byte[] input = (byte[]) objLIZ;
                Intrinsics.checkNotNullParameter(input, "input");
                String strEncodeToString = Base64.encodeToString(input, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(input, Base64.NO_WRAP)");
                jsonObject.addProperty("data", strEncodeToString);
            }
            return jsonObject;
        }

        @Override // X.InterfaceC21095917aE
        public final void LJ(C1643250skq c1643250skq, Object obj, C21095717aC context) {
            C1633160sUZ obj2 = (C1633160sUZ) obj;
            Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            Object objLIZ = obj2.LIZ();
            if (objLIZ != null) {
                c1643250skq.LIZIZ(1, (byte[]) objLIZ);
            }
        }

        @Override // X.InterfaceC21095917aE
        public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
            Object objLIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(context, "context");
            C1633160sUZ c1633160sUZ = new C1633160sUZ();
            JsonElement jsonElement = jsonObject.get("data");
            if (jsonElement != null) {
                if (jsonElement.isJsonObject()) {
                    objLIZ = jsonElement.getAsJsonObject();
                } else if (jsonElement.isJsonPrimitive()) {
                    String asString = jsonElement.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    objLIZ = C1643100skb.LIZ(asString);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown data type: ");
                    sb.append(jsonElement);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                c1633160sUZ.LIZIZ(objLIZ);
            }
            return c1633160sUZ;
        }
    };

    @SerializedName("data")
    public Object LIZ;

    public final Object LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(Object obj) {
        this.LIZ = obj;
    }
}
