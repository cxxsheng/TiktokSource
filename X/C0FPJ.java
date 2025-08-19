package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPJ extends AbstractC384060Euv {
    public final Throwable LIZ;
    public final AICreationTaskInfo LIZIZ;
    public final C0GJ3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FPJ)) {
            return false;
        }
        C0FPJ c0fpj = (C0FPJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0fpj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fpj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fpj.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0GJ3 c0gj3 = this.LIZJ;
        return iHashCode + (c0gj3 == null ? 0 : c0gj3.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error(cause=");
        sb.append(this.LIZ);
        sb.append(", taskInfo=");
        sb.append(this.LIZIZ);
        sb.append(", resultGetter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FPJ(WaveException cause, AICreationTaskInfo taskInfo, C416640GFf c416640GFf) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = cause;
        this.LIZIZ = taskInfo;
        this.LIZJ = c416640GFf;
    }
}
