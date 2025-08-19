package X;

import io.github.alexzhirkevich.compottie.internal.animation.VectorKeyframe;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ESP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ESP implements Function4<VectorKeyframe, List<? extends Float>, List<? extends Float>, Float, C0FBA> {
    public static final C0ESP a = new C0ESP();

    @Override // kotlin.jvm.functions.Function4
    public final C0FBA invoke(VectorKeyframe vectorKeyframe, List<? extends Float> list, List<? extends Float> list2, Float f) {
        VectorKeyframe BaseKeyframeAnimation = vectorKeyframe;
        List<? extends Float> s = list;
        List<? extends Float> e = list2;
        float fFloatValue = f.floatValue();
        Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(e, "e");
        return new C0FBA(C0FB9.LJFF(BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue), C0ETW.LIZ(s), C0ETW.LIZ(e)));
    }
}
