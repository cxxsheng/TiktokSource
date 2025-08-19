package X;

import com.bytedance.locallife.poi.newdetail.task.TaskStatus;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914840zot {
    public static final String LIZ(TaskStatus taskStatus) {
        Intrinsics.checkNotNullParameter(taskStatus, "<this>");
        int i = C1914820zor.LIZ[taskStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "success";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "loading";
        }
        return "fail";
    }
}
