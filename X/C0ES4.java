package X;

import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.0ES4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ES4 extends JsonContentPolymorphicSerializer<AnimatedVector2> {
    public static final C0ES4 LIZ = new C0ES4();

    public C0ES4() {
        super(Reflection.getOrCreateKotlinClass(AnimatedVector2.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<AnimatedVector2> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Integer intOrNull;
        JsonPrimitive jsonPrimitive2;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) element;
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) cj.k);
            if (C369560EUd.LIZ((JsonElement) jsonObject.get((Object) "sid"))) {
                return AnimatedVector2.Slottable.Companion.serializer();
            }
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "s");
            if (jsonElement2 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive2), Boolean.TRUE)) {
                return AnimatedVector2.Split.Companion.serializer();
            }
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "a");
            if ((jsonElement3 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null && intOrNull.intValue() == 1) || ((jsonElement instanceof JsonArray) && (((JsonArray) jsonElement).get(0) instanceof JsonObject))) {
                return AnimatedVector2.Animated.Companion.serializer();
            }
            return AnimatedVector2.Default.Companion.serializer();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid vector: ");
        sb.append(element);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
