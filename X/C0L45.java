package X;

import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L45, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L45 {
    public static final Pair<Integer, Integer> LIZ(int i, int i2, BlackAreaDetectResultWrapper blackAreaDetectResult) {
        if (blackAreaDetectResult != null && blackAreaDetectResult.getValid()) {
            Intrinsics.checkNotNullParameter(blackAreaDetectResult, "blackAreaDetectResult");
            return new Pair<>(Integer.valueOf((int) (blackAreaDetectResult.getFrameWidth() * Math.abs(blackAreaDetectResult.getX2() - blackAreaDetectResult.getX1()))), Integer.valueOf((int) (blackAreaDetectResult.getFrameHeight() * Math.abs(blackAreaDetectResult.getY2() - blackAreaDetectResult.getY1()))));
        }
        return new Pair<>(Integer.valueOf(C0G0D.LJI(Integer.valueOf(i))), Integer.valueOf(C0G0D.LJI(Integer.valueOf(i2))));
    }
}
