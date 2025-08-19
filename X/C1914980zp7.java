package X;

import com.ss.android.ugc.aweme.newdetail.task.TaskStatus;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914980zp7 {
    public static final String LIZ(TaskStatus taskStatus) {
        Intrinsics.checkNotNullParameter(taskStatus, "<this>");
        int i = C1914960zp5.LIZ[taskStatus.ordinal()];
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
