package X;

import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonTransformingSerializer;

/* renamed from: X.0ESm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369130ESm extends JsonTransformingSerializer<Boolean> {
    public C369130ESm() {
        super(BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE));
    }

    @Override // kotlinx.serialization.json.JsonTransformingSerializer
    public final JsonElement transformDeserialize(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        Integer intOrNull = JsonElementKt.getIntOrNull((JsonPrimitive) element);
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            boolean z = true;
            if (iIntValue != 1) {
                z = false;
            }
            return JsonElementKt.JsonPrimitive(Boolean.valueOf(z));
        }
        return element;
    }
}
