package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Az5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284720Az5 {
    public static byte[] LIZ(List<byte[]> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<byte[]> it = list.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += it.next().length;
            }
            byte[] bArr = new byte[length];
            int length2 = 0;
            for (byte[] bArr2 : list) {
                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                length2 += bArr2.length;
            }
            return bArr;
        }
        return new byte[0];
    }
}
