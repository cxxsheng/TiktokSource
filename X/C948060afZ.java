package X;

import com.relax.relaxframework.TransformType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948060afZ implements InterfaceC948200afn {
    public final C948290afw LIZ;

    @Override // X.InterfaceC948200afn
    public final C948030afW LIZ() {
        int value = TransformType.TranslateY.getValue();
        Double[] dArr = new Double[2];
        C948290afw c948290afw = this.LIZ;
        C948290afw c948290afw2 = null;
        if (c948290afw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("y");
            c948290afw = null;
        }
        dArr[0] = Double.valueOf(c948290afw.LIZ);
        C948290afw c948290afw3 = this.LIZ;
        if (c948290afw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("y");
        } else {
            c948290afw2 = c948290afw3;
        }
        dArr[1] = Double.valueOf(c948290afw2.LIZIZ.getValue());
        return new C948030afW(value, C948920agx.LJIIJJI(dArr));
    }

    public C948060afZ(C948290afw Transform_y) {
        Intrinsics.checkNotNullParameter(Transform_y, "Transform_y");
        this.LIZ = Transform_y;
    }
}
