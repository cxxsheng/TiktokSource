package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.18SK, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18SK {
    public final byte[] LIZ;

    public final void LIZ() {
        byte[] bArr = this.LIZ;
        byte b = bArr[3];
        String upperCase = Integer.toHexString(((b & 2) >> 1) | ((b & 224) >> 5) | ((b & 28) >> 2) | 1).toUpperCase();
        if (upperCase.length() >= 2) {
            if (upperCase.length() > 2) {
                upperCase = upperCase.substring(upperCase.length() - 2);
            }
        } else {
            while (upperCase.length() < 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("0");
                sb.append(upperCase);
                upperCase = StringBuilderCache.release(sb);
            }
        }
        bArr[3] = (byte) Integer.parseInt(upperCase, 16);
    }

    public C18SK(byte[] bArr, int i) {
        byte[] bArr2 = new byte[8];
        this.LIZ = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, 8);
    }
}
