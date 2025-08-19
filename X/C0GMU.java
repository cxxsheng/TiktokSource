package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMU {
    public final AICreationCheckResult LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0GMU) && Intrinsics.areEqual(this.LIZ, ((C0GMU) obj).LIZ);
    }

    public final int hashCode() {
        AICreationCheckResult aICreationCheckResult = this.LIZ;
        if (aICreationCheckResult == null) {
            return 0;
        }
        return aICreationCheckResult.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToolsJumperBizData(albumData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GMU() {
        this(null);
    }

    public C0GMU(AICreationCheckResult aICreationCheckResult) {
        this.LIZ = aICreationCheckResult;
    }
}
