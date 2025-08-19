package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0u2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692480u2F {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (C1693080u3D.LJIILJJIL(aweme) && !C1693090u3E.LJIJJ(aweme) && !C1693090u3E.LJIJJLI(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme, Integer num) {
        PreviewConfig previewConfigLJIJI;
        if (aweme != null && num != null) {
            num.intValue();
            if (C1693080u3D.LJIILJJIL(aweme) && C1693090u3E.LJIJJ(aweme) && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) != null) {
                long j = previewConfigLJIJI.startTime;
                PreviewConfig previewConfigLJIJI2 = C1693080u3D.LJIJI(aweme);
                if (previewConfigLJIJI2 != null) {
                    long j2 = previewConfigLJIJI2.endTime;
                    if (num.intValue() >= 0 && j >= 0 && j2 >= 0) {
                        if (!RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) new LongRange(j, j2), num.intValue())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
