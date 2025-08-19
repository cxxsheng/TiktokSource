package X;

import com.facebook.imagepipeline.image.CloseableImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886900z5p {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(CloseableImage closeableImage) {
        Intrinsics.checkNotNullParameter(closeableImage, "closeableImage");
        if (closeableImage.isRequestInternet()) {
            return 0;
        }
        if (closeableImage.isHitDiskCache()) {
            return 2;
        }
        if (closeableImage.isHitBitmapMemoryCache()) {
            return 3;
        }
        if (closeableImage.isHitEncodeMemoryCache()) {
            return 1;
        }
        return -1;
    }
}
