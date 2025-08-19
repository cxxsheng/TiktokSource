package X;

import com.facebook.imagepipeline.request.ImageRequest;

/* renamed from: X.0z3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1885280z3D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ImageRequest.CacheChoice.values().length];
        LIZ = iArr;
        try {
            iArr[ImageRequest.CacheChoice.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ImageRequest.CacheChoice.SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[ImageRequest.CacheChoice.CUSTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
