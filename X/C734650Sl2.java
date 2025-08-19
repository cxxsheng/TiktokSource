package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Sl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734650Sl2 {
    public static final int LIZLLL(int i) {
        switch (i) {
            case -11579561:
                return -328965;
            case -11447951:
                return -263172;
            case -11184811:
                return -197380;
            case -10525099:
                return -65795;
            case -9150337:
                return -131587;
            case -8220283:
                return -65794;
            case -5272244:
                return -258;
            case -2236963:
                return -13421773;
            case -1117965:
                return -13750738;
            case -1052461:
                return -10460594;
            case -593409:
                return -10594198;
            case -262152:
                return -10327715;
            case -3861:
                return -9545647;
            case -2827:
                return -9807011;
            case -805:
            case -1:
                return ViewCompat.MEASURED_STATE_MASK;
            case -777:
                return -9804194;
            case DownloadStatus.CANCELED /* -4 */:
                return -9671578;
            default:
                return -1;
        }
    }

    public static final int LIZIZ(int i, int i2, RectF[] lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        while (i < i2 && lines[i].width() == 0.0f) {
            i++;
        }
        if (i == i2) {
            return -1;
        }
        return i;
    }

    public static final void LIZ(Path path, RectF[] contours, boolean z) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(contours, "contours");
        int length = contours.length;
        int iLIZIZ = LIZIZ(0, length, contours);
        if (iLIZIZ == -1) {
            return;
        }
        RectF rectF = contours[iLIZIZ];
        path.moveTo(rectF.left, rectF.top);
        int iLIZIZ2 = iLIZIZ;
        while (iLIZIZ < length) {
            RectF rectF2 = contours[iLIZIZ];
            path.lineTo(rectF2.right, rectF2.top);
            RectF rectF3 = contours[iLIZIZ];
            path.lineTo(rectF3.right, rectF3.bottom);
            int i = length - 1;
            if (iLIZIZ != i) {
                int i2 = iLIZIZ + 1;
                if (contours[i2].width() != 0.0f) {
                    if (z) {
                        path.lineTo(contours[iLIZIZ].right, contours[i2].top);
                    }
                    iLIZIZ = i2;
                }
            }
            if (iLIZIZ2 <= iLIZIZ) {
                int i3 = iLIZIZ;
                while (true) {
                    RectF rectF4 = contours[i3];
                    path.lineTo(rectF4.left, rectF4.bottom);
                    RectF rectF5 = contours[i3];
                    path.lineTo(rectF5.left, rectF5.top);
                    if (z && i3 > iLIZIZ2) {
                        int i4 = i3 - 1;
                        path.lineTo(contours[i4].right, contours[i3].top);
                        RectF rectF6 = contours[i4];
                        path.lineTo(rectF6.right, rectF6.bottom);
                    }
                    if (i3 == iLIZIZ2) {
                        break;
                    } else {
                        i3--;
                    }
                }
            }
            RectF rectF7 = contours[iLIZIZ2];
            path.lineTo(rectF7.right, rectF7.top);
            if (iLIZIZ != i && (iLIZIZ2 = LIZIZ(iLIZIZ + 1, length, contours)) != -1) {
                RectF rectF8 = contours[iLIZIZ2];
                path.moveTo(rectF8.left, rectF8.top);
                iLIZIZ = iLIZIZ2;
            } else {
                return;
            }
        }
    }

    public static final int LJ(Paint paint, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        if (str.length() == 0 || i < 0 || i2 > str.length() || i >= i2) {
            return 0;
        }
        String strSubstring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strTrimEnd = StringsKt__StringsKt.trimEnd(strSubstring, '\n');
        int length = strTrimEnd.length();
        paint.getTextWidths(strTrimEnd, new float[length]);
        int iCeil = 0;
        for (int i3 = 0; i3 < length; i3++) {
            iCeil += (int) Math.ceil(r4[i3]);
        }
        return iCeil;
    }

    public static final Pair<RectF[], RectF> LIZJ(List<String> lines, float f, float f2, float f3, boolean z, int i, TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        int size = lines.size();
        RectF[] rectFArr = new RectF[size];
        for (int i2 = 0; i2 < size; i2++) {
            rectFArr[i2] = new RectF();
        }
        int[] iArr = new int[size];
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        int i3 = size - 1;
        float f4 = f3 - (((iCeil * size) + (i3 * f)) / 2);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (Object obj : lines) {
            int i7 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            RectF rectF = rectFArr[i4];
            rectF.top = f4;
            float f5 = f4 + iCeil;
            rectF.bottom = f5;
            f4 = f5 + f;
            int iLJ = LJ(textPaint, str, 0, str.length());
            iArr[i4] = iLJ;
            if (iLJ > i5) {
                i5 = iLJ;
                i6 = i4;
            }
            if (!z) {
                if (i == 2) {
                    float f6 = iLJ / 2.0f;
                    RectF rectF2 = rectFArr[i4];
                    rectF2.left = f2 - f6;
                    rectF2.right = f6 + f2;
                }
            } else if (i == 1) {
                RectF rectF3 = rectFArr[i4];
                rectF3.left = f2;
                rectF3.right = iLJ + f2;
            }
            i4 = i7;
        }
        if (!z) {
            if (i != 1) {
                if (i == 3) {
                    float f7 = (i5 / 2.0f) + f2;
                    for (int i8 = 0; i8 < size; i8++) {
                        RectF rectF4 = rectFArr[i8];
                        rectF4.left = f7 - iArr[i8];
                        rectF4.right = f7;
                    }
                }
            } else {
                float f8 = f2 - (i5 / 2.0f);
                for (int i9 = 0; i9 < size; i9++) {
                    RectF rectF5 = rectFArr[i9];
                    rectF5.left = f8;
                    rectF5.right = iArr[i9] + f8;
                }
            }
        } else if (i != 2) {
            if (i == 3) {
                float f9 = i5 + f2;
                for (int i10 = 0; i10 < size; i10++) {
                    RectF rectF6 = rectFArr[i10];
                    rectF6.left = f9 - iArr[i10];
                    rectF6.right = f9;
                }
            }
        } else {
            float f10 = (i5 / 2.0f) + f2;
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = iArr[i11];
                RectF rectF7 = rectFArr[i11];
                rectF7.left = f10 - (i12 / 2.0f);
                rectF7.right = (i12 / 2.0f) + f10;
            }
        }
        if (size == 0) {
            return TuplesKt.to(rectFArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
        }
        RectF rectF8 = rectFArr[i6];
        return new Pair<>(rectFArr, new RectF(rectF8.left, rectFArr[0].top, rectF8.right, rectFArr[i3].bottom));
    }
}
