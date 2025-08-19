package X;

/* renamed from: X.1Hqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374571Hqe {
    public static void LIZ(InterfaceC2373301Hob interfaceC2373301Hob, int i, long j) {
        int iNumberOfTrailingZeros = 64 - Long.numberOfTrailingZeros(j);
        if (iNumberOfTrailingZeros == 0) {
            iNumberOfTrailingZeros = 1;
        }
        int i2 = (iNumberOfTrailingZeros + 7) >> 3;
        long j2 = j >> (64 - (i2 * 8));
        C2373391Hok c2373391Hok = (C2373391Hok) interfaceC2373301Hob;
        c2373391Hok.LJIIIZ(i | ((i2 - 1) << 5));
        while (i2 > 0) {
            c2373391Hok.LJIIIZ((byte) j2);
            j2 >>= 8;
            i2--;
        }
    }

    public static void LIZIZ(InterfaceC2373301Hob interfaceC2373301Hob, int i, long j) {
        int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros == 0) {
            iNumberOfLeadingZeros = 1;
        }
        int i2 = (iNumberOfLeadingZeros + 7) >> 3;
        C2373391Hok c2373391Hok = (C2373391Hok) interfaceC2373301Hob;
        c2373391Hok.LJIIIZ(i | ((i2 - 1) << 5));
        while (i2 > 0) {
            c2373391Hok.LJIIIZ((byte) j);
            j >>= 8;
            i2--;
        }
    }
}
