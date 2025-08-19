package X;

import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonTransformingSerializer;

/* renamed from: X.0ESG, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ESG extends JsonTransformingSerializer<Float> {
    public static final C0ESG LIZ = new C0ESG();

    public C0ESG() {
        super(BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
    }

    @Override // kotlinx.serialization.json.JsonTransformingSerializer
    public final JsonElement transformDeserialize(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonArray) {
            return ((JsonArray) element).get(0);
        }
        return element;
    }
}
