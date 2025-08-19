package X;

import android.graphics.Rect;
import com.GlobalProxyLancet;
import io.noties.markwon.image.ImageSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299741EtF {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(ImageSize.Dimension dimension, float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        if (Intrinsics.areEqual("em", dimension.unit)) {
            fFloatValue = dimension.value * f;
        } else if (Intrinsics.areEqual("dp", dimension.unit)) {
            fFloatValue = (Integer.valueOf((int) dimension.value).floatValue() * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f;
        } else {
            fFloatValue = dimension.value;
        }
        return (int) fFloatValue;
    }

    public static Rect LIZIZ(ImageSize imageSize, Rect imageBounds, int i) {
        int iLIZJ;
        int iLIZJ2;
        Intrinsics.checkNotNullParameter(imageSize, "imageSize");
        Intrinsics.checkNotNullParameter(imageBounds, "imageBounds");
        ImageSize.Dimension dimension = imageSize.width;
        ImageSize.Dimension dimension2 = imageSize.height;
        float fWidth = imageBounds.width() / imageBounds.height();
        if (dimension != null) {
            if (Intrinsics.areEqual("%", dimension.unit)) {
                iLIZJ = (int) (i * (dimension.value / 100.0f));
            } else {
                iLIZJ = LIZJ(dimension, 0.0f);
            }
            if (dimension2 != null && !Intrinsics.areEqual("%", dimension2.unit)) {
                iLIZJ2 = LIZJ(dimension2, 0.0f);
            } else {
                iLIZJ2 = (int) ((iLIZJ / fWidth) + 0.5f);
            }
            return new Rect(0, 0, iLIZJ, iLIZJ2);
        }
        if (dimension2 == null || Intrinsics.areEqual("%", dimension2.unit)) {
            return imageBounds;
        }
        int iLIZJ3 = LIZJ(dimension2, 0.0f);
        return new Rect(0, 0, (int) ((iLIZJ3 * fWidth) + 0.5f), iLIZJ3);
    }

    public static Rect LIZ(int i, int i2, Rect imageBounds) {
        Intrinsics.checkNotNullParameter(imageBounds, "imageBounds");
        int iWidth = imageBounds.width();
        int iHeight = imageBounds.height();
        if (iWidth > i && iWidth > iHeight) {
            return new Rect(0, 0, i, (int) Math.min(i, Math.max((int) ((imageBounds.height() / (iWidth / i)) + 0.5f), i2)));
        }
        if (iHeight > i && iHeight > iWidth) {
            return new Rect(0, 0, (int) Math.min(i, Math.max((int) ((imageBounds.width() / (iHeight / i)) + 0.5f), i2)), i);
        }
        if (iWidth < i2 && iWidth < iHeight) {
            return new Rect(0, 0, i2, (int) Math.min(i, Math.max((int) ((imageBounds.height() / (iWidth / i2)) + 0.5f), i2)));
        }
        if (iHeight >= i2 || iHeight >= iWidth) {
            return imageBounds;
        }
        return new Rect(0, 0, (int) Math.min(i, Math.max((int) ((imageBounds.width() / (iHeight / i2)) + 0.5f), i2)), i2);
    }
}
