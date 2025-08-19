package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.090O, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090O {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final MixStruct LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C090O)) {
            return false;
        }
        C090O c090o = (C090O) obj;
        return Intrinsics.areEqual(this.LIZ, c090o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c090o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c090o.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        MixStruct mixStruct = this.LIZJ;
        return iHashCode + (mixStruct == null ? 0 : mixStruct.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchMixResult(successIds=");
        sb.append(this.LIZ);
        sb.append(", failedIds=");
        sb.append(this.LIZIZ);
        sb.append(", mixInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C090O(List<String> successIds, List<String> failedIds, MixStruct mixStruct) {
        Intrinsics.checkNotNullParameter(successIds, "successIds");
        Intrinsics.checkNotNullParameter(failedIds, "failedIds");
        this.LIZ = successIds;
        this.LIZIZ = failedIds;
        this.LIZJ = mixStruct;
    }
}
