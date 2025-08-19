package X;

import io.github.alexzhirkevich.compottie.internal.assets.ImageAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import io.github.alexzhirkevich.compottie.internal.assets.PrecompositionAsset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;

/* renamed from: X.0ESC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ESC extends JsonContentPolymorphicSerializer<LottieAsset> {
    public C0ESC() {
        super(Reflection.getOrCreateKotlinClass(LottieAsset.class));
    }

    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public final DeserializationStrategy<LottieAsset> selectDeserializer(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (JsonElementKt.getJsonObject(element).keySet().contains("layers")) {
            return PrecompositionAsset.Companion.serializer();
        }
        if (JsonElementKt.getJsonObject(element).keySet().contains("p")) {
            return ImageAsset.Companion.serializer();
        }
        return LottieAsset.UnsupportedAsset.Companion.serializer();
    }
}
