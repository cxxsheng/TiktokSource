package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.0z8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1888710z8k implements InterfaceC1888780z8r {
    public static boolean LJ;
    public final InterfaceC1889010z9E LIZ;
    public final PreverificationHelper LIZIZ;
    public final Pools.SynchronizedPool<ByteBuffer> LIZJ;
    public static final Class<?> LIZLLL = AbstractC1888710z8k.class;
    public static final byte[] LJFF = {-1, -39};

    public abstract int getBitmapSize(int i, int i2, BitmapFactory.Options options);

    public static void setOptPngDecode(boolean z) {
        LJ = z;
    }

    public static BitmapFactory.Options LIZJ(EncodedImage encodedImage, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(encodedImage.getInputStream(), null, options);
        if (options.outWidth != -1 && options.outHeight != -1) {
            options.inJustDecodeBounds = false;
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inMutable = true;
            return options;
        }
        throw new IllegalArgumentException(C1888670z8g.parseEncodedImageInfo(encodedImage));
    }

    public AbstractC1888710z8k(InterfaceC1889010z9E interfaceC1889010z9E, int i, Pools.SynchronizedPool synchronizedPool) {
        PreverificationHelper preverificationHelper;
        if (Build.VERSION.SDK_INT >= 26) {
            preverificationHelper = new PreverificationHelper();
        } else {
            preverificationHelper = null;
        }
        this.LIZIZ = preverificationHelper;
        this.LIZ = interfaceC1889010z9E;
        this.LIZJ = synchronizedPool;
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZJ.release(ByteBuffer.allocate(16384));
        }
    }

    @Override // X.InterfaceC1888780z8r
    public CloseableReference<Bitmap> decodeFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, Rect rect, boolean z) {
        boolean z2;
        BitmapFactory.Options optionsLIZJ = LIZJ(encodedImage, config);
        if (optionsLIZJ.inPreferredConfig != Bitmap.Config.ARGB_8888) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
            if (LJ && "PNG".equalsIgnoreCase(encodedImage.getImageFormat().toString()) && (encodedImage.hasAlpha() || encodedImage.is10Bit())) {
                optionsLIZJ.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            return LIZIZ(encodedImage.getInputStream(), optionsLIZJ, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return decodeFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, z);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.common.references.CloseableReference<android.graphics.Bitmap> LIZIZ(java.io.InputStream r16, android.graphics.BitmapFactory.Options r17, android.graphics.Rect r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1888710z8k.LIZIZ(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, boolean):com.facebook.common.references.CloseableReference");
    }

    public Bitmap LIZ(InputStream inputStream, BitmapFactory.Options options, int i, int i2, Bitmap bitmap) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
    }

    @Override // X.InterfaceC1888780z8r
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, Rect rect, final int i, boolean z) {
        boolean z2;
        boolean zIsCompleteAt = encodedImage.isCompleteAt(i);
        BitmapFactory.Options optionsLIZJ = LIZJ(encodedImage, config);
        final InputStream inputStream = encodedImage.getInputStream();
        Preconditions.checkNotNull(inputStream);
        if (encodedImage.getSize() > i) {
            inputStream = new FilterInputStream(inputStream, i) { // from class: X.0HkE
                public int a;
                public int b;

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int available() {
                    return Math.min(((FilterInputStream) this).in.available(), this.a);
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int read() throws IOException {
                    if (this.a == 0) {
                        return -1;
                    }
                    int i2 = ((FilterInputStream) this).in.read();
                    if (i2 != -1) {
                        this.a--;
                    }
                    return i2;
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final void reset() throws IOException {
                    if (((FilterInputStream) this).in.markSupported()) {
                        if (this.b != -1) {
                            ((FilterInputStream) this).in.reset();
                            this.a = this.b;
                            return;
                        }
                        throw new IOException("mark not set");
                    }
                    throw new IOException("mark is not supported");
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final void mark(int i2) {
                    if (((FilterInputStream) this).in.markSupported()) {
                        ((FilterInputStream) this).in.mark(i2);
                        this.b = this.a;
                    }
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final long skip(long j) throws IOException {
                    long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.a));
                    this.a = (int) (this.a - jSkip);
                    return jSkip;
                }

                {
                    super(inputStream);
                    if (inputStream != null) {
                        if (i >= 0) {
                            this.a = i;
                            this.b = -1;
                            return;
                        }
                        throw new IllegalArgumentException("limit must be >= 0");
                    }
                    throw null;
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int read(byte[] bArr, int i2, int i3) throws IOException {
                    int i4 = this.a;
                    if (i4 == 0) {
                        return -1;
                    }
                    int i5 = ((FilterInputStream) this).in.read(bArr, i2, Math.min(i3, i4));
                    if (i5 > 0) {
                        this.a -= i5;
                    }
                    return i5;
                }
            };
        }
        if (!zIsCompleteAt) {
            final byte[] bArr = LJFF;
            inputStream = new FilterInputStream(inputStream, bArr) { // from class: X.0HkG
                public final byte[] a;
                public int b;
                public int c;

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int read() throws IOException {
                    int i2 = ((FilterInputStream) this).in.read();
                    if (i2 != -1) {
                        return i2;
                    }
                    int i3 = this.b;
                    byte[] bArr2 = this.a;
                    if (i3 >= bArr2.length) {
                        return -1;
                    }
                    this.b = i3 + 1;
                    return bArr2[i3] & 255;
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final void reset() throws IOException {
                    if (((FilterInputStream) this).in.markSupported()) {
                        ((FilterInputStream) this).in.reset();
                        this.b = this.c;
                        return;
                    }
                    throw new IOException("mark is not supported");
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int read(byte[] bArr2) {
                    return read(bArr2, 0, bArr2.length);
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final void mark(int i2) {
                    if (((FilterInputStream) this).in.markSupported()) {
                        super.mark(i2);
                        this.c = this.b;
                    }
                }

                {
                    super(inputStream);
                    inputStream.getClass();
                    this.a = bArr;
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public final int read(byte[] bArr2, int i2, int i3) throws IOException {
                    int i4 = ((FilterInputStream) this).in.read(bArr2, i2, i3);
                    if (i4 != -1) {
                        return i4;
                    }
                    int i5 = 0;
                    if (i3 == 0) {
                        return 0;
                    }
                    while (i5 < i3) {
                        int i6 = this.b;
                        byte[] bArr3 = this.a;
                        if (i6 >= bArr3.length) {
                            break;
                        }
                        this.b = i6 + 1;
                        int i7 = bArr3[i6] & 255;
                        if (i7 == -1) {
                            break;
                        }
                        bArr2[i2 + i5] = (byte) i7;
                        i5++;
                    }
                    if (i5 <= 0) {
                        return -1;
                    }
                    return i5;
                }
            };
        }
        if (optionsLIZJ.inPreferredConfig != Bitmap.Config.ARGB_8888) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
            return LIZIZ(inputStream, optionsLIZJ, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, i, z);
            }
            throw e;
        }
    }
}
