package Y;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;

/* loaded from: classes17.dex */
public class AObjectS117S0000000_23 implements Function1 {
    public final int $t;

    public static final Object invoke$1(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        return Boolean.TRUE;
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
            default:
                return null;
        }
    }

    public AObjectS117S0000000_23(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS117S0000000_23 aObjectS117S0000000_23, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 0);
        return ((Function0) it).invoke();
    }

    public static final Object invoke$2(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        ClassSerialDescriptorBuilder buildClassSerialDescriptor = (ClassSerialDescriptorBuilder) obj;
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.element("days", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt__CollectionsKt.emptyList(), false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        ClassSerialDescriptorBuilder buildClassSerialDescriptor = (ClassSerialDescriptorBuilder) obj;
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.element("months", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt__CollectionsKt.emptyList(), false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        ClassSerialDescriptorBuilder buildClassSerialDescriptor = (ClassSerialDescriptorBuilder) obj;
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.element("nanoseconds", LongSerializer.INSTANCE.getDescriptor(), CollectionsKt__CollectionsKt.emptyList(), false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        boolean z;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.longValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$6(AObjectS117S0000000_23 aObjectS117S0000000_23, Object obj) {
        boolean z;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.longValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
