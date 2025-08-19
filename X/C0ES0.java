package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.0ES0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ES0 extends JsonContentPolymorphicSerializer<AnimatedGradient> {
    public static final C0ES0 LIZ = new C0ES0();

    public C0ES0() {
        super(Reflection.getOrCreateKotlinClass(AnimatedGradient.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<AnimatedGradient> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) element;
            if (C369560EUd.LIZ((JsonElement) jsonObject.get((Object) "sid"))) {
                return AnimatedGradient.Slottable.Companion.serializer();
            }
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "a");
            if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && JsonElementKt.getInt(jsonPrimitive) == 1) {
                return AnimatedGradient.Animated.Companion.serializer();
            }
            return AnimatedGradient.Default.Companion.serializer();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid gradient: ");
        sb.append(element);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
