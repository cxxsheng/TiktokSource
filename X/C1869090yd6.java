package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Arrays;
import kotlin.text.Charsets;

/* renamed from: X.0yd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869090yd6 {
    /* JADX WARN: Multi-variable type inference failed */
    public static C1869130ydA<String> LIZ(int i, byte[] bArr) {
        if (i >= bArr.length || i >= bArr.length) {
            return null;
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i < bArr.length && i3 == 1) {
            int i5 = bArr[i] & 255;
            i3 = i5 >> 7;
            i2 |= (i5 & NitaOptAB.OPEN_ALL) << (i4 * 7);
            i++;
            i4++;
        }
        C1869130ydA c1869130ydA = new C1869130ydA(i, Integer.valueOf(i2), null);
        int i6 = c1869130ydA.LIZ;
        int iIntValue = ((Integer) c1869130ydA.LIZIZ).intValue() + i6;
        if (iIntValue > bArr.length) {
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i6, iIntValue);
        return new C1869130ydA<>(iIntValue, new String(bArrCopyOfRange, Charsets.UTF_8), bArrCopyOfRange);
    }
}
