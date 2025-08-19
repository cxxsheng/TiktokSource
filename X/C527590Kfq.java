package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527590Kfq {
    public final String LIZ;
    public final C527780Kg9 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527590Kfq)) {
            return false;
        }
        C527590Kfq c527590Kfq = (C527590Kfq) obj;
        return Intrinsics.areEqual(this.LIZ, c527590Kfq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c527590Kfq.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C527780Kg9 c527780Kg9 = this.LIZIZ;
        return iHashCode + (c527780Kg9 != null ? c527780Kg9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPFPMsgInfoWrapper(clientId=");
        sb.append(this.LIZ);
        sb.append(", groupPFPMsgInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C527590Kfq(String str, C527780Kg9 c527780Kg9) {
        this.LIZ = str;
        this.LIZIZ = c527780Kg9;
    }
}
