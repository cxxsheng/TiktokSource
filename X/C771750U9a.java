package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771750U9a {
    public final boolean LIZ;
    public final TaskStatus LIZIZ;
    public final boolean LIZJ;

    public C771750U9a() {
        this(false, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771750U9a)) {
            return false;
        }
        C771750U9a c771750U9a = (C771750U9a) obj;
        return this.LIZ == c771750U9a.LIZ && Intrinsics.areEqual(this.LIZIZ, c771750U9a.LIZIZ) && this.LIZJ == c771750U9a.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        TaskStatus taskStatus = this.LIZIZ;
        return ((i + (taskStatus == null ? 0 : taskStatus.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatePreprocessEvent(updatePreprocessData=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", showOrHidePreprocessFailedView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771750U9a(boolean z, TaskStatus taskStatus, int i) {
        z = (i & 1) != 0 ? false : z;
        taskStatus = (i & 2) != 0 ? null : taskStatus;
        this.LIZ = z;
        this.LIZIZ = taskStatus;
        this.LIZJ = false;
    }
}
