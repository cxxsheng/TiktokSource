package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessagePriority;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590200rNH {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C1590200rNH(List<Integer> list) {
        this.LIZ = LIZ(0, list);
        this.LIZIZ = LIZ(1, list);
        this.LIZJ = LIZ(2, list);
    }

    public final int LIZIZ(PSMessagePriority priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        int i = C1590220rNJ.LIZ[priority.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.LIZIZ;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.LIZJ;
        }
        return this.LIZ;
    }

    public static int LIZ(int i, List list) {
        if (list != null && i >= 0 && i < list.size()) {
            return ((Number) list.get(i)).intValue();
        }
        return 1;
    }
}
