package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;

/* renamed from: X.170R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170R {
    public final InterfaceC20923716nY LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public C170R(InterfaceC20923716nY interfaceC20923716nY) {
        this.LIZ = interfaceC20923716nY;
    }

    public final void LIZ(Bitmap bitmap, C170S c170s) {
        int i;
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int i3 = (i2 * 3) / 2;
        byte[] bArr = new byte[i3];
        int i4 = (i2 * 5) / 4;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < height; i7++) {
            int i8 = 0;
            while (i8 < width) {
                int i9 = iArr[i6];
                int i10 = (16711680 & i9) >> 16;
                int i11 = (65280 & i9) >> 8;
                int i12 = (i9 & 255) >> 0;
                int i13 = (((((i10 * 66) + (i11 * 129)) + (i12 * 25)) + 128) >> 8) + 16;
                int i14 = (((((i10 * (-38)) - (i11 * 74)) + (i12 * 112)) + 128) >> 8) + 128;
                int i15 = (((((i10 * 112) - (i11 * 94)) - (i12 * 18)) + 128) >> 8) + 128;
                int i16 = i5 + 1;
                if (i13 < 0) {
                    i13 = 0;
                } else if (i13 > 255) {
                    i13 = 255;
                }
                bArr[i5] = (byte) i13;
                if (i7 % 2 == 0 && i6 % 2 == 0) {
                    int i17 = i4 + 1;
                    if (i15 < 0) {
                        i15 = 0;
                        i = 255;
                    } else {
                        i = 255;
                        if (i15 > 255) {
                            i15 = 255;
                        }
                    }
                    bArr[i4] = (byte) i15;
                    int i18 = i2 + 1;
                    if (i14 < 0) {
                        i14 = 0;
                    } else if (i14 > i) {
                        i14 = 255;
                    }
                    bArr[i2] = (byte) i14;
                    i2 = i18;
                    i4 = i17;
                }
                i6++;
                i8++;
                i5 = i16;
            }
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
        if (byteBufferAllocateDirect != null) {
            byteBufferAllocateDirect.put(bArr);
            byteBufferAllocateDirect.position(0);
        }
        if (c170s != null) {
            InterfaceC20923716nY interfaceC20923716nY = this.LIZ;
            if (interfaceC20923716nY != null) {
                interfaceC20923716nY.LJJLJLI(String.valueOf(bitmap.hashCode()), new C20993716yq(c170s), System.currentTimeMillis() * 1000);
            }
            InterfaceC20923716nY interfaceC20923716nY2 = this.LIZ;
            if (interfaceC20923716nY2 != null) {
                interfaceC20923716nY2.LJJLIIIJLLLLLLLZ();
            }
        }
    }
}
