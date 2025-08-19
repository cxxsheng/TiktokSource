package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;

/* renamed from: X.0TuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766020TuX {
    public static Bitmap LIZ(int i, int i2, byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return null;
        }
        if (length == i * i2 * 4) {
            int i3 = length / 4;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 <= i3 - 1; i4++) {
                int i5 = i4 * 4;
                byte b = bArr[i5];
                int i6 = (((b >> 4) & 15) * 16) + (b & 15);
                byte b2 = bArr[i5 + 1];
                int i7 = (((b2 >> 4) & 15) * 16) + (b2 & 15);
                byte b3 = bArr[i5 + 2];
                byte b4 = bArr[i5 + 3];
                iArr[i4] = (((((b4 >> 4) & 15) * 16) + (b4 & 15)) << 24) | (i6 << 16) | (i7 << 8) | ((((b3 >> 4) & 15) * 16) + (b3 & 15));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, i, i2, Bitmap.Config.ARGB_8888);
        }
        throw new ArrayStoreException();
    }
}
