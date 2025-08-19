package X;

import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.0ES1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ES1 extends JsonContentPolymorphicSerializer<AnimatedColor> {
    public static final C0ES1 LIZ = new C0ES1();

    public C0ES1() {
        super(Reflection.getOrCreateKotlinClass(AnimatedColor.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<AnimatedColor> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonObject) {
            if (C369560EUd.LIZ((JsonElement) ((JsonObject) element).get((Object) "sid"))) {
                return AnimatedColor.Slottable.Companion.serializer();
            }
            Object obj = JsonElementKt.getJsonObject(element).get((Object) cj.k);
            if (obj != null) {
                JsonElement jsonElement = (JsonElement) obj;
                JsonElement jsonElement2 = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) "a");
                if ((jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null && intOrNull.intValue() == 1) || ((jsonElement instanceof JsonArray) && (((JsonArray) jsonElement).get(0) instanceof JsonObject))) {
                    return AnimatedColor.Animated.Companion.serializer();
                }
                return AnimatedColor.Default.Companion.serializer();
            }
            "Animated shape must have 'k' parameter".toString();
            throw new IllegalArgumentException("Animated shape must have 'k' parameter");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid color: ");
        sb.append(element);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
