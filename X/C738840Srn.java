package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Srn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738840Srn {
    public static final C738850Sro LIZ(BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        float fLIZ = C901003Xh.LIZ(2.0f);
        RectF rectFLJJJJIZL = baseSticker.LJJJJIZL();
        rectFLJJJJIZL.inset(fLIZ, fLIZ);
        PointF[] pointFArrLIZIZ = C726540SVd.LIZIZ(rectFLJJJJIZL);
        float radians = (float) Math.toRadians(baseSticker.LJJJJLI());
        int i = 0;
        do {
            PointF pointFLIZIZ = C733580SjJ.LIZIZ(rectFLJJJJIZL.centerX(), rectFLJJJJIZL.centerY(), radians, pointFArrLIZIZ[i]);
            Intrinsics.checkNotNullExpressionValue(pointFLIZIZ, "rotatePoint(...)");
            pointFArrLIZIZ[i] = pointFLIZIZ;
            i++;
        } while (i < 4);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hitRect:");
        sb.append(rectFLJJJJIZL);
        c743850Szs.LJIILIIL("FlashMobBottomList", "regionPointsWithRotate", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("leftTop:");
        sb2.append(pointFArrLIZIZ[0]);
        c743850Szs.LJIILIIL("FlashMobBottomList", "regionPointsWithRotate", StringBuilderCache.release(sb2));
        return new C738850Sro(pointFArrLIZIZ, rectFLJJJJIZL);
    }
}
