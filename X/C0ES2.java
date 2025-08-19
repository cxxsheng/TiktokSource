package X;

import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonTransformingSerializer;

/* renamed from: X.0ES2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ES2 extends JsonContentPolymorphicSerializer<AnimatedNumber> {
    public static final C0ES2 LIZ = new C0ES2();

    public C0ES2() {
        super(Reflection.getOrCreateKotlinClass(AnimatedNumber.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<AnimatedNumber> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonPrimitive) {
            return new JsonTransformingSerializer<AnimatedNumber.Default>() { // from class: X.0ESJ
                {
                    AnimatedNumber.Default.Companion.serializer();
                }

                @Override // kotlinx.serialization.json.JsonTransformingSerializer
                public final JsonElement transformDeserialize(JsonElement element2) {
                    Intrinsics.checkNotNullParameter(element2, "element");
                    return new JsonObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(cj.k, element2)));
                }
            };
        }
        if ((element instanceof JsonObject) && C369560EUd.LIZ((JsonElement) ((JsonObject) element).get((Object) "sid"))) {
            return AnimatedNumber.Slottable.Companion.serializer();
        }
        Object obj = JsonElementKt.getJsonObject(element).get((Object) cj.k);
        if (obj != null) {
            Object obj2 = (JsonElement) obj;
            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) "a");
            if ((jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null && intOrNull.intValue() == 1) || (obj2 instanceof JsonObject) || ((obj2 instanceof JsonArray) && (CollectionsKt___CollectionsKt.firstOrNull((List) obj2) instanceof JsonObject))) {
                return AnimatedNumber.Animated.Companion.serializer();
            }
            return AnimatedNumber.Default.Companion.serializer();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Illegal animated number encoding: ");
        sb.append(element);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
