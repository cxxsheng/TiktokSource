package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0kHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317420kHJ {
    public static final boolean LIZ(RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(remindEvent, "<this>");
        if (remindEvent.LIZIZ() != 0) {
            Platform platform = Platform.LIZ;
            long jLIZIZ = remindEvent.LIZIZ();
            platform.getClass();
            LongRange longRangeLIZLLL = Platform.LIZLLL(5, jLIZIZ);
            long first = longRangeLIZLLL.getFirst();
            long last = longRangeLIZLLL.getLast();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (first > jCurrentTimeMillis || jCurrentTimeMillis > last) {
                return true;
            }
        }
        return false;
    }
}
