package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.share.SharedAvailableStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776960UTb {
    public final String LIZ;
    public final SharedAvailableStatus LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776960UTb)) {
            return false;
        }
        C776960UTb c776960UTb = (C776960UTb) obj;
        return Intrinsics.areEqual(this.LIZ, c776960UTb.LIZ) && this.LIZIZ == c776960UTb.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SharedAvailableStatus sharedAvailableStatus = this.LIZIZ;
        return iHashCode + (sharedAvailableStatus != null ? sharedAvailableStatus.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharedMediaStatus(id=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C776960UTb(String str, SharedAvailableStatus sharedAvailableStatus) {
        this.LIZ = str;
        this.LIZIZ = sharedAvailableStatus;
    }
}
