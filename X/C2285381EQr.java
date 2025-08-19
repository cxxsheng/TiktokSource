package X;

import android.util.LongSparseArray;

/* renamed from: X.1EQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285381EQr implements InterfaceC2285351EQo {
    public long LIZ;

    @Override // X.InterfaceC2285351EQo
    public final InterfaceC2285421EQv LIZ() {
        return new InterfaceC2285421EQv() { // from class: X.1EQs
            public final LongSparseArray<Long> LIZ = new LongSparseArray<>();

            @Override // X.InterfaceC2285421EQv
            public final long LIZ(long j) {
                Long lValueOf = this.LIZ.get(j);
                if (lValueOf == null) {
                    C2285381EQr c2285381EQr = this.LIZIZ;
                    long j2 = c2285381EQr.LIZ;
                    c2285381EQr.LIZ = 1 + j2;
                    lValueOf = Long.valueOf(j2);
                    this.LIZ.put(j, lValueOf);
                }
                return lValueOf.longValue();
            }
        };
    }
}
