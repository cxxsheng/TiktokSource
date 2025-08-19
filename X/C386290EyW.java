package X;

import X.AbstractC386260EyT;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386290EyW<V extends AbstractC386260EyT> implements InterfaceC386100EyD {
    public final InterfaceC386350Eyc LIZ;
    public V LIZIZ;
    public V LIZJ;
    public V LIZLLL;

    @Override // X.InterfaceC386100EyD
    public final /* synthetic */ boolean isInfinite() {
        return false;
    }

    public C386290EyW(InterfaceC386350Eyc interfaceC386350Eyc) {
        this.LIZ = interfaceC386350Eyc;
    }

    public C386290EyW(final InterfaceC386320EyZ interfaceC386320EyZ) {
        this(new InterfaceC386350Eyc() { // from class: X.0Eyb
            @Override // X.InterfaceC386350Eyc
            public final InterfaceC386320EyZ get(int i) {
                return interfaceC386320EyZ;
            }
        });
    }

    @Override // X.InterfaceC386100EyD
    public final long LIZ(V v, V v2, V v3) {
        Iterator<Integer> it = RangesKt___RangesKt.until(0, v.LIZIZ()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            jMax = Math.max(jMax, this.LIZ.get(iNextInt).LIZLLL(v.LIZ(iNextInt), v2.LIZ(iNextInt), v3.LIZ(iNextInt)));
        }
        return jMax;
    }

    @Override // X.InterfaceC386100EyD
    public final V LJ(V v, V v2, V v3) {
        if (this.LIZLLL == null) {
            V v4 = (V) v3.LIZJ();
            Intrinsics.checkNotNull(v4, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZLLL = v4;
        }
        V v5 = this.LIZLLL;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            v5 = null;
        }
        int iLIZIZ = v5.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v6 = this.LIZLLL;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
                v6 = null;
            }
            v6.LJ(this.LIZ.get(i).LIZJ(v.LIZ(i), v2.LIZ(i), v3.LIZ(i)), i);
        }
        V v7 = this.LIZLLL;
        if (v7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            return null;
        }
        return v7;
    }

    @Override // X.InterfaceC386100EyD
    public final V LIZLLL(long j, V v, V v2, V v3) {
        if (this.LIZJ == null) {
            V v4 = (V) v3.LIZJ();
            Intrinsics.checkNotNull(v4, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZJ = v4;
        }
        V v5 = this.LIZJ;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v5 = null;
        }
        int iLIZIZ = v5.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v6 = this.LIZJ;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                v6 = null;
            }
            v6.LJ(this.LIZ.get(i).LIZIZ(v.LIZ(i), v2.LIZ(i), v3.LIZ(i), j), i);
        }
        V v7 = this.LIZJ;
        if (v7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            return null;
        }
        return v7;
    }

    @Override // X.InterfaceC386100EyD
    public final V LJFF(long j, V v, V v2, V v3) {
        if (this.LIZIZ == null) {
            V v4 = (V) v.LIZJ();
            Intrinsics.checkNotNull(v4, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZIZ = v4;
        }
        V v5 = this.LIZIZ;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            v5 = null;
        }
        int iLIZIZ = v5.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v6 = this.LIZIZ;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                v6 = null;
            }
            v6.LJ(this.LIZ.get(i).LJ(v.LIZ(i), v2.LIZ(i), v3.LIZ(i), j), i);
        }
        V v7 = this.LIZIZ;
        if (v7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            return null;
        }
        return v7;
    }
}
