package X;

import android.graphics.ImageFormat;
import android.media.Image;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;

/* renamed from: X.0vxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766390vxS {
    public static byte[] LIZ(Image image) {
        int i;
        byte[] bArr;
        int i2;
        int width = image.getWidth();
        int height = image.getHeight();
        int i3 = width >> 1;
        int i4 = height >> 1;
        int i5 = width * height;
        int i6 = i5 >> 2;
        byte[] bArr2 = new byte[(ImageFormat.getBitsPerPixel(35) * i5) / 8];
        byte[] bArr3 = new byte[i6];
        byte[] bArr4 = new byte[i6];
        Image.Plane[] planes = image.getPlanes();
        for (int i7 = 0; i7 < planes.length; i7++) {
            ByteBuffer buffer = planes[i7].getBuffer();
            if (i7 != 0) {
                if (i7 != 1 && i7 != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected num of planes: ");
                    sb.append(i7);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                int pixelStride = planes[i7].getPixelStride();
                int rowStride = planes[i7].getRowStride();
                if (i7 == 1) {
                    bArr = bArr3;
                } else {
                    bArr = bArr4;
                }
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < i4; i10++) {
                    int i11 = 0;
                    while (i11 < i3) {
                        bArr[i9] = buffer.get(i8);
                        i8 += pixelStride;
                        i11++;
                        i9++;
                    }
                    if (pixelStride == 2) {
                        i2 = rowStride - width;
                    } else if (pixelStride == 1) {
                        i2 = rowStride - i3;
                    }
                    i8 += i2;
                }
            } else {
                int pixelStride2 = planes[i7].getPixelStride();
                int rowStride2 = planes[i7].getRowStride();
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < height; i14++) {
                    int i15 = 0;
                    while (i15 < width) {
                        bArr2[i12] = buffer.get(i13);
                        i13 += pixelStride2;
                        i15++;
                        i12++;
                    }
                    if (pixelStride2 == 2) {
                        i = width * 2;
                    } else if (pixelStride2 == 1) {
                        i = i3 * 2;
                    }
                    i13 += rowStride2 - i;
                }
            }
        }
        System.arraycopy(bArr3, 0, bArr2, i5, i6);
        System.arraycopy(bArr4, 0, bArr2, i5 + i6, i6);
        return bArr2;
    }
}
