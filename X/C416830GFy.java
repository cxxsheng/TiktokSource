package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416830GFy {
    public final String LIZ;
    public final int LIZIZ;
    public final AICreationTaskInfo LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C416830GFy) {
            return CheckNpe.checkEqual(((C416830GFy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCQueryInput:%s,%s,%s", LIZ());
    }

    public C416830GFy(String querySource, int i, AICreationTaskInfo taskInfo) {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = querySource;
        this.LIZIZ = i;
        this.LIZJ = taskInfo;
    }
}
