package X;

import com.bytedance.express.command.Instruction;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.TypeCastException;

/* renamed from: X.02kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C719602kh {
    public static final JsonObject LIZ(Instruction instruction) {
        JsonElement jsonPrimitive;
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("i", new JsonPrimitive((Number) Integer.valueOf(instruction.getI())));
        switch (C1F1I.LIZ[C1F1J.LIZ((instruction.getI() << 18) >> 28).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                Object v = instruction.getV();
                if (v != null) {
                    jsonPrimitive = new JsonPrimitive((Number) v);
                    break;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
            case 5:
                Object v2 = instruction.getV();
                if (v2 != null) {
                    jsonPrimitive = new JsonPrimitive((Character) v2);
                    break;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Char");
                }
            case 6:
                Object v3 = instruction.getV();
                if (v3 != null) {
                    jsonPrimitive = new JsonPrimitive((String) v3);
                    break;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            case 7:
                Object v4 = instruction.getV();
                if (v4 != null) {
                    jsonPrimitive = new JsonPrimitive((Boolean) v4);
                    break;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
            case 8:
                jsonPrimitive = JsonNull.INSTANCE;
                break;
            default:
                throw new IllegalArgumentException("unsupported primitive type");
        }
        jsonObject.add("v", jsonPrimitive);
        return jsonObject;
    }
}
