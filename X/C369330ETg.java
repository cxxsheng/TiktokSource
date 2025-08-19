package X;

import android.graphics.CornerPathEffect;
import io.github.alexzhirkevich.compottie.internal.shapes.RoundShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369330ETg {
    public static final void LIZ(RoundShape roundShape, InterfaceC369350ETi paint, C0EV2 state) {
        Intrinsics.checkNotNullParameter(roundShape, "<this>");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(roundShape.LIZJ))).booleanValue()) {
            float fFloatValue = roundShape.LIZLLL.LIZIZ(state).floatValue();
            if (fFloatValue > 1.0f) {
                InterfaceC369410ETo.LIZ.getClass();
                C369340ETh.LIZ(paint, new C369400ETn(new CornerPathEffect(fFloatValue)));
            }
        }
    }
}
