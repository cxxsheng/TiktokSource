package X;

import com.amap.api.col.s.cj;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.0ES6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ES6 extends JsonContentPolymorphicSerializer<AnimatedShape> {
    public static final C0ES6 LIZ = new C0ES6();

    public C0ES6() {
        super(Reflection.getOrCreateKotlinClass(AnimatedShape.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<AnimatedShape> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(element, "element");
        if (C369560EUd.LIZ((JsonElement) JsonElementKt.getJsonObject(element).get((Object) "sid"))) {
            return AnimatedShape.Slottable.Companion.serializer();
        }
        Object obj = JsonElementKt.getJsonObject(element).get((Object) cj.k);
        if (obj != null) {
            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) "a");
            if ((jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null && intOrNull.intValue() == 0) || (obj instanceof JsonObject)) {
                return AnimatedShape.Default.Companion.serializer();
            }
            return AnimatedShape.Animated.Companion.serializer();
        }
        "Animated shape must have 'k' parameter".toString();
        throw new IllegalArgumentException("Animated shape must have 'k' parameter");
    }
}
