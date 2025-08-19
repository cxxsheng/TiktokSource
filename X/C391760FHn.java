package X;

import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391760FHn implements C0F3U {
    public final C0F4Z a;
    public final NodeMeasuringIntrinsics.IntrinsicMinMax b;
    public final NodeMeasuringIntrinsics.IntrinsicWidthHeight c;

    @Override // X.C0F4Z
    public final Object LJJJ() {
        return this.a.LJJJ();
    }

    @Override // X.C0F4Z
    public final int LJ(int i) {
        return this.a.LJ(i);
    }

    @Override // X.C0F4Z
    public final int LJIIIIZZ(int i) {
        return this.a.LJIIIIZZ(i);
    }

    @Override // X.C0F4Z
    public final int LJIILJJIL(int i) {
        return this.a.LJIILJJIL(i);
    }

    @Override // X.C0F4Z
    public final int LJIILL(int i) {
        return this.a.LJIILL(i);
    }

    @Override // X.C0F3U
    public final C0FCX LJJI(long j) {
        final int iLJIILJJIL;
        final int iLJ;
        final int iLJII = 32767;
        if (this.c == NodeMeasuringIntrinsics.IntrinsicWidthHeight.Width) {
            if (this.b == NodeMeasuringIntrinsics.IntrinsicMinMax.Max) {
                iLJ = this.a.LJIILL(C0F43.LJI(j));
            } else {
                iLJ = this.a.LJ(C0F43.LJI(j));
            }
            if (C0F43.LIZJ(j)) {
                iLJII = C0F43.LJI(j);
            }
            return new C0FCX(iLJ, iLJII) { // from class: X.0FHo
                @Override // X.C0FCX
                public final void LJJJJLL(long j2, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
                }

                {
                    LJJJJZ(C386400Eyh.LIZ(iLJ, iLJII));
                }
            };
        }
        if (this.b == NodeMeasuringIntrinsics.IntrinsicMinMax.Max) {
            iLJIILJJIL = this.a.LJIIIIZZ(C0F43.LJII(j));
        } else {
            iLJIILJJIL = this.a.LJIILJJIL(C0F43.LJII(j));
        }
        if (C0F43.LIZLLL(j)) {
            iLJII = C0F43.LJII(j);
        }
        return new C0FCX(iLJII, iLJIILJJIL) { // from class: X.0FHo
            @Override // X.C0FCX
            public final void LJJJJLL(long j2, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
            }

            {
                LJJJJZ(C386400Eyh.LIZ(iLJII, iLJIILJJIL));
            }
        };
    }

    public C391760FHn(C0F4Z c0f4z, NodeMeasuringIntrinsics.IntrinsicMinMax intrinsicMinMax, NodeMeasuringIntrinsics.IntrinsicWidthHeight intrinsicWidthHeight) {
        this.a = c0f4z;
        this.b = intrinsicMinMax;
        this.c = intrinsicWidthHeight;
    }
}
