package Y;

import X.AbstractC386850EzQ;
import X.C0EUM;
import X.C0F8F;
import X.C0FLS;
import X.C0FYI;
import X.C389590F9e;
import X.C398170Fca;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedGradient;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVectorN;
import io.github.alexzhirkevich.compottie.internal.assets.ImageAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import io.github.alexzhirkevich.compottie.internal.assets.PrecompositionAsset;
import io.github.alexzhirkevich.compottie.internal.effects.BlurEffect;
import io.github.alexzhirkevich.compottie.internal.effects.DropShadowEffect;
import io.github.alexzhirkevich.compottie.internal.effects.EffectValue;
import io.github.alexzhirkevich.compottie.internal.effects.FillEffect;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.effects.TintEffect;
import io.github.alexzhirkevich.compottie.internal.layers.ImageLayer;
import io.github.alexzhirkevich.compottie.internal.layers.NullLayer;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer;
import io.github.alexzhirkevich.compottie.internal.layers.ShapeLayer;
import io.github.alexzhirkevich.compottie.internal.layers.SolidColorLayer;
import io.github.alexzhirkevich.compottie.internal.layers.TextLayer;
import io.github.alexzhirkevich.compottie.internal.shapes.EllipseShape;
import io.github.alexzhirkevich.compottie.internal.shapes.FillShape;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape;
import io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape;
import io.github.alexzhirkevich.compottie.internal.shapes.GroupShape;
import io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape;
import io.github.alexzhirkevich.compottie.internal.shapes.PathShape;
import io.github.alexzhirkevich.compottie.internal.shapes.PolystarShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RectShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RepeaterShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RoundShape;
import io.github.alexzhirkevich.compottie.internal.shapes.Shape;
import io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape;
import io.github.alexzhirkevich.compottie.internal.shapes.TransformShape;
import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.modules.PolymorphicModuleBuilder;
import kotlinx.serialization.modules.SerializersModuleBuilder;

/* loaded from: classes54.dex */
public class AObjectS104S0000000_8 implements Function1 {
    public final int $t;

    public static final Object invoke$14(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return Boolean.valueOf(((Character) obj).charValue() == '.');
    }

    public static final Object invoke$15(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return Boolean.valueOf(((Character) obj).charValue() == '(');
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    public AObjectS104S0000000_8(int i) {
        this.$t = i;
    }

    public static final Object invoke$10(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return Shape.UnsupportedShape.Companion.serializer();
    }

    public static final Object invoke$11(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return LayerEffect.UnsupportedEffect.Companion.serializer();
    }

    public static final Object invoke$12(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return EffectValue.Unsupported.Companion.serializer();
    }

    public static final Object invoke$16(AObjectS104S0000000_8 aObjectS104S0000000_8, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS104S0000000_8 aObjectS104S0000000_8, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS104S0000000_8 aObjectS104S0000000_8, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS104S0000000_8 aObjectS104S0000000_8, Object drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return NullLayer.Companion.serializer();
    }

    public static final Object invoke$9(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        return LottieAsset.UnsupportedAsset.Companion.serializer();
    }

    public static final Object invoke$0(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        C0F8F semantics = (C0F8F) obj;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C0FLS.LIZJ(semantics, 0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        AbstractC386850EzQ keyframes = (AbstractC386850EzQ) obj;
        Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
        keyframes.LIZ = 90;
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        boolean z;
        char cCharValue = ((Character) obj).charValue();
        if (!Character.isDigit(cCharValue) && cCharValue != '.') {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$20(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        C0F8F semantics = (C0F8F) obj;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        semantics.LIZ(SemanticsProperties.LIZIZ, CollectionsKt__CollectionsJVMKt.listOf("关闭"));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        C0FYI open = (C0FYI) obj;
        Intrinsics.checkNotNullParameter(open, "$this$open");
        open.getClass();
        open.LIZ = "/kmp/play_feedback/error_video_select";
        open.LIZ("krouter-builtin_status_bar_color_key", "#FFF3F3F4");
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) it.getKey());
        sb.append('=');
        sb.append(C398170Fca.LIZ(it.getValue().toString()));
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$6(AObjectS104S0000000_8 aObjectS104S0000000_8, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null) {
            CommonSubscribePanelTaskManager.LIZ(commonSubscribePanelTask.LIZ, new C389590F9e(-2003, "首页页面切换", Integer.valueOf(commonSubscribePanelTask.hashCode()), false, null, 24));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS104S0000000_8 aObjectS104S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setLenient(true);
        Json.setAllowTrailingComma(true);
        SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
        PolymorphicModuleBuilder polymorphicModuleBuilder = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(C0EUM.class), null);
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(ShapeLayer.class), ShapeLayer.Companion.serializer());
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(NullLayer.class), NullLayer.Companion.serializer());
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(ImageLayer.class), ImageLayer.Companion.serializer());
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(PrecompositionLayer.class), PrecompositionLayer.Companion.serializer());
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(TextLayer.class), TextLayer.Companion.serializer());
        polymorphicModuleBuilder.subclass(Reflection.getOrCreateKotlinClass(SolidColorLayer.class), SolidColorLayer.Companion.serializer());
        polymorphicModuleBuilder.defaultDeserializer(new AObjectS104S0000000_8(8));
        polymorphicModuleBuilder.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder2 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(LottieAsset.class), null);
        polymorphicModuleBuilder2.subclass(Reflection.getOrCreateKotlinClass(ImageAsset.class), ImageAsset.Companion.serializer());
        polymorphicModuleBuilder2.subclass(Reflection.getOrCreateKotlinClass(PrecompositionAsset.class), PrecompositionAsset.Companion.serializer());
        polymorphicModuleBuilder2.defaultDeserializer(new AObjectS104S0000000_8(9));
        polymorphicModuleBuilder2.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder3 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(Shape.class), null);
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(EllipseShape.class), EllipseShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(FillShape.class), FillShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(GradientFillShape.class), GradientFillShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(GradientStrokeShape.class), GradientStrokeShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(GroupShape.class), GroupShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(MergePathsShape.class), MergePathsShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(PathShape.class), PathShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(PolystarShape.class), PolystarShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(RectShape.class), RectShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(RepeaterShape.class), RepeaterShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(RoundShape.class), RoundShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(SolidStrokeShape.class), SolidStrokeShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(TransformShape.class), TransformShape.Companion.serializer());
        polymorphicModuleBuilder3.subclass(Reflection.getOrCreateKotlinClass(TrimPathShape.class), TrimPathShape.Companion.serializer());
        polymorphicModuleBuilder3.defaultDeserializer(new AObjectS104S0000000_8(10));
        polymorphicModuleBuilder3.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder4 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(LayerEffect.class), null);
        polymorphicModuleBuilder4.subclass(Reflection.getOrCreateKotlinClass(BlurEffect.class), BlurEffect.Companion.serializer());
        polymorphicModuleBuilder4.subclass(Reflection.getOrCreateKotlinClass(FillEffect.class), FillEffect.Companion.serializer());
        polymorphicModuleBuilder4.subclass(Reflection.getOrCreateKotlinClass(TintEffect.class), TintEffect.Companion.serializer());
        polymorphicModuleBuilder4.subclass(Reflection.getOrCreateKotlinClass(DropShadowEffect.class), DropShadowEffect.Companion.serializer());
        polymorphicModuleBuilder4.defaultDeserializer(new AObjectS104S0000000_8(11));
        polymorphicModuleBuilder4.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder5 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(EffectValue.class), null);
        polymorphicModuleBuilder5.subclass(Reflection.getOrCreateKotlinClass(EffectValue.Slider.class), EffectValue.Slider.Companion.serializer());
        polymorphicModuleBuilder5.subclass(Reflection.getOrCreateKotlinClass(EffectValue.CheckBox.class), EffectValue.CheckBox.Companion.serializer());
        polymorphicModuleBuilder5.subclass(Reflection.getOrCreateKotlinClass(EffectValue.Color.class), EffectValue.Color.Companion.serializer());
        polymorphicModuleBuilder5.subclass(Reflection.getOrCreateKotlinClass(EffectValue.Angle.class), EffectValue.Angle.Companion.serializer());
        polymorphicModuleBuilder5.defaultDeserializer(new AObjectS104S0000000_8(12));
        polymorphicModuleBuilder5.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder6 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedColor.class), null);
        polymorphicModuleBuilder6.subclass(Reflection.getOrCreateKotlinClass(AnimatedColor.Default.class), AnimatedColor.Default.Companion.serializer());
        polymorphicModuleBuilder6.subclass(Reflection.getOrCreateKotlinClass(AnimatedColor.Animated.class), AnimatedColor.Animated.Companion.serializer());
        polymorphicModuleBuilder6.subclass(Reflection.getOrCreateKotlinClass(AnimatedColor.Slottable.class), AnimatedColor.Slottable.Companion.serializer());
        polymorphicModuleBuilder6.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder7 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedGradient.class), null);
        polymorphicModuleBuilder7.subclass(Reflection.getOrCreateKotlinClass(AnimatedGradient.Default.class), AnimatedGradient.Default.Companion.serializer());
        polymorphicModuleBuilder7.subclass(Reflection.getOrCreateKotlinClass(AnimatedGradient.Animated.class), AnimatedGradient.Animated.Companion.serializer());
        polymorphicModuleBuilder7.subclass(Reflection.getOrCreateKotlinClass(AnimatedGradient.Slottable.class), AnimatedGradient.Slottable.Companion.serializer());
        polymorphicModuleBuilder7.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder8 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedShape.class), null);
        polymorphicModuleBuilder8.subclass(Reflection.getOrCreateKotlinClass(AnimatedShape.Default.class), AnimatedShape.Default.Companion.serializer());
        polymorphicModuleBuilder8.subclass(Reflection.getOrCreateKotlinClass(AnimatedShape.Animated.class), AnimatedShape.Animated.Companion.serializer());
        polymorphicModuleBuilder8.subclass(Reflection.getOrCreateKotlinClass(AnimatedShape.Slottable.class), AnimatedShape.Slottable.Companion.serializer());
        polymorphicModuleBuilder8.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder9 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedNumber.class), null);
        polymorphicModuleBuilder9.subclass(Reflection.getOrCreateKotlinClass(AnimatedNumber.Default.class), AnimatedNumber.Default.Companion.serializer());
        polymorphicModuleBuilder9.subclass(Reflection.getOrCreateKotlinClass(AnimatedNumber.Animated.class), AnimatedNumber.Animated.Companion.serializer());
        polymorphicModuleBuilder9.subclass(Reflection.getOrCreateKotlinClass(AnimatedNumber.Slottable.class), AnimatedNumber.Slottable.Companion.serializer());
        polymorphicModuleBuilder9.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder10 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedVector2.class), null);
        polymorphicModuleBuilder10.subclass(Reflection.getOrCreateKotlinClass(AnimatedVector2.Default.class), AnimatedVector2.Default.Companion.serializer());
        polymorphicModuleBuilder10.subclass(Reflection.getOrCreateKotlinClass(AnimatedVector2.Animated.class), AnimatedVector2.Animated.Companion.serializer());
        polymorphicModuleBuilder10.subclass(Reflection.getOrCreateKotlinClass(AnimatedVector2.Split.class), AnimatedVector2.Split.Companion.serializer());
        polymorphicModuleBuilder10.subclass(Reflection.getOrCreateKotlinClass(AnimatedVector2.Slottable.class), AnimatedVector2.Slottable.Companion.serializer());
        polymorphicModuleBuilder10.buildTo(serializersModuleBuilder);
        PolymorphicModuleBuilder polymorphicModuleBuilder11 = new PolymorphicModuleBuilder(Reflection.getOrCreateKotlinClass(AnimatedVectorN.class), null);
        polymorphicModuleBuilder11.subclass(Reflection.getOrCreateKotlinClass(AnimatedVectorN.Default.class), AnimatedVectorN.Default.Companion.serializer());
        polymorphicModuleBuilder11.subclass(Reflection.getOrCreateKotlinClass(AnimatedVectorN.Animated.class), AnimatedVectorN.Animated.Companion.serializer());
        polymorphicModuleBuilder11.buildTo(serializersModuleBuilder);
        Json.setSerializersModule(serializersModuleBuilder.build());
        return Unit.INSTANCE;
    }
}
