package X;

import X.AbstractC386260EyT;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386190EyM<V extends AbstractC386260EyT> implements InterfaceC386150EyI<V> {
    public final int LIZ;
    public final int LIZIZ;
    public final C0ESX LIZJ;
    public final C386290EyW<V> LIZLLL;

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
        return this.LIZIZ;
    }

    @Override // X.InterfaceC386150EyI
    public final int LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC386100EyD
    public final long LIZ(AbstractC386260EyT abstractC386260EyT, AbstractC386260EyT abstractC386260EyT2, AbstractC386260EyT abstractC386260EyT3) {
        return (LIZIZ() + LIZJ()) * 1000000;
    }

    public C386190EyM(final int i, final int i2, final C0ESX c0esx) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c0esx;
        this.LIZLLL = new C386290EyW<>(new InterfaceC386320EyZ(i, i2, c0esx) { // from class: X.0EyN
            public final int LIZ;
            public final int LIZIZ;
            public final C0ESX LIZJ;

            @Override // X.InterfaceC386000Ey3
            public final InterfaceC386100EyD LIZ(InterfaceC386270EyU interfaceC386270EyU) {
                return new C386290EyW(this);
            }

            {
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = c0esx;
            }

            @Override // X.InterfaceC386320EyZ
            public final float LIZJ(float f, float f2, float f3) {
                return LIZIZ(f, f2, f3, LIZLLL(f, f2, f3));
            }

            @Override // X.InterfaceC386320EyZ
            public final long LIZLLL(float f, float f2, float f3) {
                return (this.LIZIZ + this.LIZ) * 1000000;
            }

            @Override // X.InterfaceC386320EyZ
            public final float LIZIZ(float f, float f2, float f3, long j) {
                long jCoerceIn = RangesKt___RangesKt.coerceIn((j / 1000000) - this.LIZIZ, 0L, this.LIZ);
                if (jCoerceIn < 0) {
                    return 0.0f;
                }
                if (jCoerceIn == 0) {
                    return f3;
                }
                return (LJ(f, f2, f3, jCoerceIn * 1000000) - LJ(f, f2, f3, (jCoerceIn - 1) * 1000000)) * 1000.0f;
            }

            @Override // X.InterfaceC386320EyZ
            public final float LJ(float f, float f2, float f3, long j) {
                float f4;
                long jCoerceIn = RangesKt___RangesKt.coerceIn((j / 1000000) - this.LIZIZ, 0L, this.LIZ);
                int i3 = this.LIZ;
                if (i3 == 0) {
                    f4 = 1.0f;
                } else {
                    f4 = jCoerceIn / i3;
                }
                float fLIZ = this.LIZJ.LIZ(RangesKt___RangesKt.coerceIn(f4, 0.0f, 1.0f));
                return (f * (1 - fLIZ)) + (f2 * fLIZ);
            }
        });
    }

    @Override // X.InterfaceC386100EyD
    public final V LIZLLL(long j, V v, V v2, V v3) {
        return (V) this.LIZLLL.LIZLLL(j, v, v2, v3);
    }

    @Override // X.InterfaceC386100EyD
    public final V LJFF(long j, V v, V v2, V v3) {
        return (V) this.LIZLLL.LJFF(j, v, v2, v3);
    }
}
