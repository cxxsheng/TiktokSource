package X;

import com.facebook.imageformat.ImageFormat;

/* renamed from: X.0z9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889400z9r implements ImageFormat.FormatChecker {
    public static final ImageFormat LIZ = new ImageFormat("DNG", "dng");
    public static final byte[] LIZIZ = {73, 73, 42, 0};
    public static final byte[] LIZJ = {77, 77, 0, 42};

    @Override // com.facebook.imageformat.ImageFormat.FormatChecker
    public final int getHeaderSize() {
        return LIZIZ.length;
    }

    @Override // com.facebook.imageformat.ImageFormat.FormatChecker
    public final ImageFormat determineFormat(byte[] bArr, int i) {
        byte[] bArr2 = LIZIZ;
        if (i < bArr2.length) {
            return null;
        }
        if (!C1889370z9o.LIZJ(bArr, bArr2) && !C1889370z9o.LIZJ(bArr, LIZJ)) {
            return null;
        }
        return LIZ;
    }
}
