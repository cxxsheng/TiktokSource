package X;

import io.github.alexzhirkevich.compottie.internal.assets.CharacterPath;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;

/* renamed from: X.0ETY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETY extends JsonContentPolymorphicSerializer<CharacterPath> {
    public C0ETY() {
        super(Reflection.getOrCreateKotlinClass(CharacterPath.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<CharacterPath> selectDeserializer(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (JsonElementKt.getJsonObject(element).containsKey((Object) "shapes")) {
            return CharacterPath.Shapes.Companion.serializer();
        }
        return CharacterPath.Precomp.Companion.serializer();
    }
}
