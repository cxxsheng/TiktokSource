package X;

import com.relax.relaxframework.TransformType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948050afY implements InterfaceC948200afn {
    public final C948290afw LIZ;

    @Override // X.InterfaceC948200afn
    public final C948030afW LIZ() {
        int value = TransformType.TranslateX.getValue();
        Double[] dArr = new Double[2];
        C948290afw c948290afw = this.LIZ;
        C948290afw c948290afw2 = null;
        if (c948290afw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("x");
            c948290afw = null;
        }
        dArr[0] = Double.valueOf(c948290afw.LIZ);
        C948290afw c948290afw3 = this.LIZ;
        if (c948290afw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("x");
        } else {
            c948290afw2 = c948290afw3;
        }
        dArr[1] = Double.valueOf(c948290afw2.LIZIZ.getValue());
        return new C948030afW(value, C948920agx.LJIIJJI(dArr));
    }

    public C948050afY(C948290afw Transform_x) {
        Intrinsics.checkNotNullParameter(Transform_x, "Transform_x");
        this.LIZ = Transform_x;
    }
}
