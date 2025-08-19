package androidx.compose.foundation.layout;

import X.C0F24;
import X.C0F3U;
import X.C0F3Y;
import X.C0F41;
import X.C0F42;
import X.C0F43;
import X.C0F45;
import X.C0FCX;
import X.C0FH2;
import X.C389400F8l;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.ui.node.NodeCoordinator;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class BoxMeasurePolicy implements C0FH2 {
    public final C0F24 LIZ;
    public final boolean LIZIZ;

    @Override // X.C0FH2
    public final /* synthetic */ int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZ(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZIZ(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZLLL(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZJ(this, nodeCoordinator, list, i);
    }

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BoxMeasurePolicy) {
            return CheckNpe.checkEqual(((BoxMeasurePolicy) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BoxMeasurePolicy:%s,%s", LJFF());
    }

    public BoxMeasurePolicy(C0F24 c0f24, boolean z) {
        this.LIZ = c0f24;
        this.LIZIZ = z;
    }

    @Override // X.C0FH2
    public final InterfaceC387300F0j LJ(final InterfaceC387420F0v interfaceC387420F0v, final List<? extends C0F3U> list, long j) {
        long jLIZ;
        int i;
        int i2;
        C0F3Y c0f3y;
        C0F3Y c0f3y2;
        final C0FCX c0fcxLJJI;
        final int iMax;
        final int iMax2;
        C0F3Y c0f3y3;
        if (list.isEmpty()) {
            return interfaceC387420F0v.LJJIL(C0F43.LJIIIZ(j), C0F43.LJIIIIZZ(j), MapsKt__MapsKt.emptyMap(), AFLambdaS360S0000000_8.get$arr$(37));
        }
        if (this.LIZIZ) {
            jLIZ = j;
        } else {
            jLIZ = C0F43.LIZ(j, 0, 0, 0, 0, 10);
        }
        if (list.size() == 1) {
            final C0F3U c0f3u = list.get(0);
            Object objLJJJ = c0f3u.LJJJ();
            if ((objLJJJ instanceof C0F3Y) && (c0f3y3 = (C0F3Y) objLJJJ) != null && c0f3y3.o) {
                iMax = C0F43.LJIIIZ(j);
                iMax2 = C0F43.LJIIIIZZ(j);
                c0fcxLJJI = c0f3u.LJJI(C0F41.LIZJ(C0F43.LJIIIZ(j), C0F43.LJIIIIZZ(j)));
            } else {
                c0fcxLJJI = c0f3u.LJJI(jLIZ);
                iMax = Math.max(C0F43.LJIIIZ(j), c0fcxLJJI.a);
                iMax2 = Math.max(C0F43.LJIIIIZZ(j), c0fcxLJJI.b);
            }
            return interfaceC387420F0v.LJJIL(iMax, iMax2, MapsKt__MapsKt.emptyMap(), new Function1<C0F45, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0F45 c0f45) {
                    BoxKt.LIZIZ(c0f45, c0fcxLJJI, c0f3u, interfaceC387420F0v.getLayoutDirection(), iMax, iMax2, this.LIZ);
                    return Unit.INSTANCE;
                }
            });
        }
        final C0FCX[] c0fcxArr = new C0FCX[list.size()];
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = C0F43.LJIIIZ(j);
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = C0F43.LJIIIIZZ(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            C0F3U c0f3u2 = list.get(i3);
            Object objLJJJ2 = c0f3u2.LJJJ();
            if ((objLJJJ2 instanceof C0F3Y) && (c0f3y2 = (C0F3Y) objLJJJ2) != null && c0f3y2.o) {
                z = true;
            } else {
                C0FCX c0fcxLJJI2 = c0f3u2.LJJI(jLIZ);
                c0fcxArr[i3] = c0fcxLJJI2;
                intRef.element = Math.max(intRef.element, c0fcxLJJI2.a);
                intRef2.element = Math.max(intRef2.element, c0fcxLJJI2.b);
            }
        }
        if (z) {
            int i4 = intRef.element;
            if (i4 != Integer.MAX_VALUE) {
                i = i4;
            } else {
                i = 0;
            }
            int i5 = intRef2.element;
            if (i5 != Integer.MAX_VALUE) {
                i2 = i5;
            } else {
                i2 = 0;
            }
            long jLIZ2 = C0F42.LIZ(i, i4, i2, i5);
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                C0F3U c0f3u3 = list.get(i6);
                Object objLJJJ3 = c0f3u3.LJJJ();
                if ((objLJJJ3 instanceof C0F3Y) && (c0f3y = (C0F3Y) objLJJJ3) != null && c0f3y.o) {
                    c0fcxArr[i6] = c0f3u3.LJJI(jLIZ2);
                }
            }
        }
        return interfaceC387420F0v.LJJIL(intRef.element, intRef2.element, MapsKt__MapsKt.emptyMap(), new Function1<C0F45, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0F45 c0f45) {
                C0F45 c0f452 = c0f45;
                C0FCX[] c0fcxArr2 = c0fcxArr;
                List<C0F3U> list2 = list;
                InterfaceC387420F0v interfaceC387420F0v2 = interfaceC387420F0v;
                Ref.IntRef intRef3 = intRef;
                Ref.IntRef intRef4 = intRef2;
                BoxMeasurePolicy boxMeasurePolicy = this;
                int length = c0fcxArr2.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length) {
                    C0FCX c0fcx = c0fcxArr2[i7];
                    Intrinsics.checkNotNull(c0fcx, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    BoxKt.LIZIZ(c0f452, c0fcx, list2.get(i8), interfaceC387420F0v2.getLayoutDirection(), intRef3.element, intRef4.element, boxMeasurePolicy.LIZ);
                    i7++;
                    i8++;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
