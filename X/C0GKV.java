package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKV extends C0GKX {
    public final String LIZ = "next";
    public final AICreationTaskInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GKV)) {
            return false;
        }
        C0GKV c0gkv = (C0GKV) obj;
        return Intrinsics.areEqual(this.LIZ, c0gkv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gkv.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AICreationTaskInfo aICreationTaskInfo = this.LIZIZ;
        return iHashCode + (aICreationTaskInfo == null ? 0 : aICreationTaskInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QUERYSUCCESS(clickType=");
        sb.append(this.LIZ);
        sb.append(", taskInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GKV(AICreationTaskInfo aICreationTaskInfo) {
        this.LIZIZ = aICreationTaskInfo;
    }
}
