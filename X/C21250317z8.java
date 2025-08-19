package X;

import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.JsonOrBytesJvm;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21250317z8 {
    public static final C21250517zA LIZ = new InterfaceC21250017z5<JsonObject>() { // from class: X.17zA
        public final JsonParser LIZ = new JsonParser();
        public final Type LIZIZ = JsonObject.class;
        public final C260340A2b LIZJ = C260350A2c.LIZIZ("JsonObject(string)");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            JsonParser jsonParser = this.LIZ;
            Object objInvoke = read.invoke(C260390A2g.LIZJ);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            JsonObject asJsonObject = GsonProtectorUtils.parse(jsonParser, (String) objInvoke).getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
            return asJsonObject;
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonObject jsonObject) {
            JsonObject value = jsonObject;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return new JsonPrimitive(value.toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC21250017z5
        public final JsonObject LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            if (json instanceof JsonPrimitive) {
                JsonObject asJsonObject = GsonProtectorUtils.parse(this.LIZ, json.getAsString()).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                return asJsonObject;
            }
            if (json instanceof JsonObject) {
                return json;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot convert ");
            sb.append(json);
            sb.append(" to JsonObject");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonObject jsonObject) {
            JsonObject value = jsonObject;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            String string = value.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            context.LIZLLL(i, string);
        }
    };
    public static final C21250617zB LIZIZ = new InterfaceC21250017z5<JsonArray>() { // from class: X.17zB
        public final JsonParser LIZ = new JsonParser();
        public final Type LIZIZ = JsonArray.class;
        public final C260340A2b LIZJ = C260350A2c.LIZIZ("JsonArray(string)");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            JsonParser jsonParser = this.LIZ;
            Object objInvoke = read.invoke(C260390A2g.LIZJ);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            JsonArray asJsonArray = GsonProtectorUtils.parse(jsonParser, (String) objInvoke).getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            return asJsonArray;
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonArray jsonArray) {
            JsonArray value = jsonArray;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return new JsonPrimitive(value.toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC21250017z5
        public final JsonArray LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            if (json instanceof JsonPrimitive) {
                JsonArray asJsonArray = GsonProtectorUtils.parse(this.LIZ, json.getAsString()).getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                return asJsonArray;
            }
            if (json instanceof JsonArray) {
                return json;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot convert ");
            sb.append(json);
            sb.append(" to JsonObject");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonArray jsonArray) {
            JsonArray value = jsonArray;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            String string = value.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            context.LIZLLL(i, string);
        }
    };
    public static final C21250417z9 LIZJ = new InterfaceC21250017z5<JsonObject>() { // from class: X.17z9
        public final JsonParser LIZ = new JsonParser();
        public final Type LIZIZ = JsonObject.class;
        public final C260340A2b LIZJ = C260350A2c.LIZIZ("JsonObject");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            throw new UnsupportedOperationException();
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonObject jsonObject) {
            JsonObject value = jsonObject;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC21250017z5
        public final JsonObject LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            if (!(json instanceof JsonObject)) {
                if (json instanceof JsonPrimitive) {
                    JsonObject asJsonObject = GsonProtectorUtils.parse(this.LIZ, json.getAsString()).getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                    return asJsonObject;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot convert ");
                sb.append(json);
                sb.append(" to JsonObject");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            return json;
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonObject value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException();
        }
    };
    public static final C21250717zC LIZLLL = new InterfaceC21250017z5<JsonArray>() { // from class: X.17zC
        public final JsonParser LIZ = new JsonParser();
        public final Type LIZIZ = JsonArray.class;
        public final C260340A2b LIZJ = C260350A2c.LIZIZ("JsonArray");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            throw new UnsupportedOperationException();
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonArray jsonArray) {
            JsonArray value = jsonArray;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC21250017z5
        public final JsonArray LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            if (!(json instanceof JsonArray)) {
                if (json instanceof JsonPrimitive) {
                    JsonArray asJsonArray = GsonProtectorUtils.parse(this.LIZ, json.getAsString()).getAsJsonArray();
                    Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                    return asJsonArray;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot convert ");
                sb.append(json);
                sb.append(" to JsonObject");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            return json;
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonArray value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException();
        }
    };
    public static final C21250117z6 LJ = new InterfaceC21250017z5<JsonElement>() { // from class: X.17z6
        public final Type LIZ = JsonElement.class;
        public final C260340A2b LIZIZ = C260350A2c.LIZIZ("JsonElement");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            throw new UnsupportedOperationException();
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonElement jsonElement) {
            JsonElement value = jsonElement;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            return json;
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonElement value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException();
        }
    };
    public static final C21249817z3 LJFF = new InterfaceC21250017z5<JsonOrBytesJvm>() { // from class: X.17z3
        public final Type LIZ = JsonOrBytesJvm.class;
        public final C260340A2b LIZIZ = C260350A2c.LIZIZ("JsonOrBytes");

        @Override // X.InterfaceC21250017z5
        public final Type LIZJ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final C260340A2b getType() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC21250017z5
        public final Object LIZLLL(AObjectS204S0200000_43 read) {
            Intrinsics.checkNotNullParameter(read, "read");
            Object objInvoke = read.invoke(C0A2Y.LIZJ);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bytes = (byte[]) objInvoke;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new JsonOrBytesJvm(null, bytes);
        }

        @Override // X.InterfaceC21250017z5
        public final JsonOrBytesJvm LJ(Gson gson, JsonElement json) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(json, "json");
            return new JsonOrBytesJvm(json);
        }

        @Override // X.InterfaceC21250017z5
        public final JsonElement LIZ(Gson gson, JsonOrBytesJvm jsonOrBytesJvm) {
            JsonOrBytesJvm value = jsonOrBytesJvm;
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(value, "value");
            return value.LIZIZ();
        }

        @Override // X.InterfaceC21250017z5
        public final void LIZIZ(C1643250skq context, int i, JsonOrBytesJvm jsonOrBytesJvm) {
            JsonOrBytesJvm value = jsonOrBytesJvm;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            context.LIZIZ(i, (byte[]) value.LJ.getValue());
        }
    };
    public static final AObjectS134S0000000_43 LJI = new AObjectS134S0000000_43(51);
}
