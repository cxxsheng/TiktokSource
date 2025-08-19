package X;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739390Ssg {
    public static final String LIZJ(int i) {
        String string = C2317371Fga.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final int LIZ(float f) {
        return (int) ((f * C2268221DjV.LIZIZ().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final PointF[] LIZIZ(FlashMobInteractCommonStickerView flashMobInteractCommonStickerView) {
        Intrinsics.checkNotNullParameter(flashMobInteractCommonStickerView, "<this>");
        Rect rect = new Rect();
        flashMobInteractCommonStickerView.getGlobalVisibleRect(rect);
        PointF[] pointFArrLIZIZ = C726540SVd.LIZIZ(new RectF(rect));
        float fCenterX = rect.centerX();
        float fCenterY = rect.centerY();
        float radians = (float) Math.toRadians(flashMobInteractCommonStickerView.getRotation());
        int i = 0;
        do {
            PointF pointFLIZIZ = C733580SjJ.LIZIZ(fCenterX, fCenterY, radians, pointFArrLIZIZ[i]);
            Intrinsics.checkNotNullExpressionValue(pointFLIZIZ, "rotatePoint(...)");
            pointFArrLIZIZ[i] = pointFLIZIZ;
            i++;
        } while (i < 4);
        return pointFArrLIZIZ;
    }
}
