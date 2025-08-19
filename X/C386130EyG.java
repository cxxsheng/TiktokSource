package X;

/* renamed from: X.0EyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386130EyG<T> implements InterfaceC386140EyH<T> {
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public C386130EyG() {
        this(0);
    }

    public C386130EyG(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC386000Ey3
    public final <V extends AbstractC386260EyT> InterfaceC386150EyI<V> LIZ(InterfaceC386270EyU<T, V> interfaceC386270EyU) {
        final int i = this.LIZ;
        return (InterfaceC386150EyI<V>) new InterfaceC386150EyI<V>(i) { // from class: X.0EyF
            public final int LIZ;

            @Override // X.InterfaceC386150EyI
            public final int LIZJ() {
                return 0;
            }

            @Override // X.InterfaceC386100EyD
            public final V LIZLLL(long j, V v, V v2, V v3) {
                return v3;
            }

            @Override // X.InterfaceC386100EyD
            public final /* synthetic */ AbstractC386260EyT LJ(AbstractC386260EyT abstractC386260EyT, AbstractC386260EyT abstractC386260EyT2, AbstractC386260EyT abstractC386260EyT3) {
                return C386110EyE.LIZ(this, abstractC386260EyT, abstractC386260EyT2, abstractC386260EyT3);
            }

            @Override // X.InterfaceC386100EyD
            public final /* synthetic */ boolean isInfinite() {
                return false;
            }

            @Override // X.InterfaceC386150EyI
            public final int LIZIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = i;
            }

            @Override // X.InterfaceC386100EyD
            public final long LIZ(AbstractC386260EyT abstractC386260EyT, AbstractC386260EyT abstractC386260EyT2, AbstractC386260EyT abstractC386260EyT3) {
                return LIZIZ() * 1000000;
            }

            @Override // X.InterfaceC386100EyD
            public final V LJFF(long j, V v, V v2, V v3) {
                if (j < this.LIZ * 1000000) {
                    return v;
                }
                return v2;
            }
        };
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386130EyG) || ((C386130EyG) obj).LIZ != this.LIZ) {
            return false;
        }
        return true;
    }
}
