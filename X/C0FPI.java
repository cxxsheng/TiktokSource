package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPI extends AbstractC384060Euv {
    public final AICreationTaskInfo LIZ;
    public final C0GJ3 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FPI)) {
            return false;
        }
        C0FPI c0fpi = (C0FPI) obj;
        return Intrinsics.areEqual(this.LIZ, c0fpi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fpi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0GJ3 c0gj3 = this.LIZIZ;
        return iHashCode + (c0gj3 == null ? 0 : c0gj3.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(taskInfo=");
        sb.append(this.LIZ);
        sb.append(", resultGetter=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FPI(AICreationTaskInfo taskInfo, C416640GFf c416640GFf) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = taskInfo;
        this.LIZIZ = c416640GFf;
    }
}
