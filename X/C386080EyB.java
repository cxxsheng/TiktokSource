package X;

import androidx.compose.animation.core.RepeatMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386080EyB<T> implements InterfaceC386000Ey3<T> {
    public final InterfaceC386140EyH<T> LIZ;
    public final RepeatMode LIZIZ;
    public final long LIZJ;

    public C386080EyB() {
        throw null;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    @Override // X.InterfaceC386000Ey3
    public final <V extends AbstractC386260EyT> InterfaceC386100EyD<V> LIZ(InterfaceC386270EyU<T, V> interfaceC386270EyU) {
        final InterfaceC386150EyI<V> interfaceC386150EyILIZ = this.LIZ.LIZ((InterfaceC386270EyU) interfaceC386270EyU);
        final RepeatMode repeatMode = this.LIZIZ;
        final long j = this.LIZJ;
        return (InterfaceC386100EyD<V>) new InterfaceC386100EyD<V>(interfaceC386150EyILIZ, repeatMode, j) { // from class: X.0EyC
            public final InterfaceC386150EyI<V> LIZ;
            public final RepeatMode LIZIZ;
            public final long LIZJ;
            public final long LIZLLL;

            @Override // X.InterfaceC386100EyD
            public final long LIZ(V v, V v2, V v3) {
                return Long.MAX_VALUE;
            }

            @Override // X.InterfaceC386100EyD
            public final /* synthetic */ AbstractC386260EyT LJ(AbstractC386260EyT abstractC386260EyT, AbstractC386260EyT abstractC386260EyT2, AbstractC386260EyT abstractC386260EyT3) {
                return C386110EyE.LIZ(this, abstractC386260EyT, abstractC386260EyT2, abstractC386260EyT3);
            }

            @Override // X.InterfaceC386100EyD
            public final boolean isInfinite() {
                return true;
            }

            public final long LJI(long j2) {
                long j3 = this.LIZLLL;
                if (j2 + j3 <= 0) {
                    return 0L;
                }
                long j4 = j2 + j3;
                long j5 = this.LIZJ;
                long j6 = j4 / j5;
                if (this.LIZIZ != RepeatMode.Restart && j6 % 2 != 0) {
                    return ((j6 + 1) * j5) - j4;
                }
                Long.signum(j6);
                return j4 - (j6 * j5);
            }

            {
                this.LIZ = interfaceC386150EyILIZ;
                this.LIZIZ = repeatMode;
                this.LIZJ = (interfaceC386150EyILIZ.LIZIZ() + interfaceC386150EyILIZ.LIZJ()) * 1000000;
                this.LIZLLL = j * 1000000;
            }

            @Override // X.InterfaceC386100EyD
            public final V LIZLLL(long j2, V v, V v2, V v3) {
                return (V) this.LIZ.LIZLLL(LJI(j2), v, v2, LJII(j2, v, v3, v2));
            }

            @Override // X.InterfaceC386100EyD
            public final V LJFF(long j2, V v, V v2, V v3) {
                return (V) this.LIZ.LJFF(LJI(j2), v, v2, LJII(j2, v, v3, v2));
            }

            public final V LJII(long j2, V v, V v2, V v3) {
                long j3 = this.LIZLLL;
                long j4 = j2 + j3;
                long j5 = this.LIZJ;
                if (j4 <= j5) {
                    return v2;
                }
                return (V) this.LIZ.LIZLLL(j5 - j3, v, v3, v2);
            }
        };
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386080EyB)) {
            return false;
        }
        C386080EyB c386080EyB = (C386080EyB) obj;
        if (!Intrinsics.areEqual(c386080EyB.LIZ, this.LIZ) || c386080EyB.LIZIZ != this.LIZIZ || c386080EyB.LIZJ != this.LIZJ) {
            return false;
        }
        return true;
    }

    public C386080EyB(InterfaceC386140EyH interfaceC386140EyH, RepeatMode repeatMode, long j) {
        this.LIZ = interfaceC386140EyH;
        this.LIZIZ = repeatMode;
        this.LIZJ = j;
    }
}
