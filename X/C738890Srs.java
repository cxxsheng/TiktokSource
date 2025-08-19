package X;

import android.graphics.PointF;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Srs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738890Srs {
    public static final /* synthetic */ int LIZ = 0;

    public static PointF LIZ(int[] iArr, PointF normalizedStickerSize, Ratio ratioMode) {
        int i;
        Intrinsics.checkNotNullParameter(normalizedStickerSize, "normalizedStickerSize");
        Intrinsics.checkNotNullParameter(ratioMode, "ratioMode");
        if (iArr != null && iArr.length == 2) {
            int i2 = iArr[0];
            if (i2 > 0 && (i = iArr[1]) > 0 && i2 > i) {
                C736350Snm.LIZ.getClass();
                int[] iArrLIZ = C738900Srt.LIZ(C736350Snm.LJIIJJI(null), C736350Snm.LJII(null), iArr);
                return new PointF(C734770SlE.LIZ(normalizedStickerSize.x, null) / iArrLIZ[0], C734770SlE.LIZLLL(normalizedStickerSize.y, null) / iArrLIZ[1]);
            }
            if (ratioMode == Ratio.RATIO_9_TO_16 || i2 == 0) {
                return normalizedStickerSize;
            }
            C736350Snm.LIZ.getClass();
            float fLJIIJJI = normalizedStickerSize.x * C736350Snm.LJIIJJI(null);
            int i3 = iArr[0];
            float f = i3;
            normalizedStickerSize.x = fLJIIJJI / f;
            float f2 = normalizedStickerSize.y;
            float f3 = iArr[1];
            float f4 = (i3 / 3) * 4;
            float f5 = (f2 * f3) / f4;
            normalizedStickerSize.y = f5;
            if (ratioMode == Ratio.RATIO_1_TO_1) {
                normalizedStickerSize.y = (f5 * f3) / f;
            } else {
                normalizedStickerSize.y = (f5 * f3) / f4;
                return normalizedStickerSize;
            }
        }
        return normalizedStickerSize;
    }
}
