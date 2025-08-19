package X;

import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925516nq {
    public final C20987116xm LIZ;
    public final ILinkReplyResult LIZIZ;
    public final long LIZJ;
    public final ILinkerMessage LIZLLL;
    public final AbstractC20957716t2 LJ;

    public C20925516nq() {
        this(null, null, 0L, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20925516nq)) {
            return false;
        }
        C20925516nq c20925516nq = (C20925516nq) obj;
        return Intrinsics.areEqual(this.LIZ, c20925516nq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20925516nq.LIZIZ) && this.LIZJ == c20925516nq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20925516nq.LIZLLL) && Intrinsics.areEqual(this.LJ, c20925516nq.LJ);
    }

    public final int hashCode() {
        C20987116xm c20987116xm = this.LIZ;
        int iHashCode = (c20987116xm == null ? 0 : c20987116xm.hashCode()) * 31;
        ILinkReplyResult iLinkReplyResult = this.LIZIZ;
        int iHashCode2 = iLinkReplyResult == null ? 0 : iLinkReplyResult.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ILinkerMessage iLinkerMessage = this.LIZLLL;
        int iHashCode3 = (i + (iLinkerMessage == null ? 0 : iLinkerMessage.hashCode())) * 31;
        AbstractC20957716t2 abstractC20957716t2 = this.LJ;
        return iHashCode3 + (abstractC20957716t2 != null ? abstractC20957716t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchToAnchorContext(params=");
        sb.append(this.LIZ);
        sb.append(", replyResult=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", replyMessage=");
        sb.append(this.LIZLLL);
        sb.append(", sideEffect=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20925516nq(C20987116xm c20987116xm, ILinkReplyResult iLinkReplyResult, long j, ILinkerMessage iLinkerMessage, AbstractC20957716t2 abstractC20957716t2, int i) {
        c20987116xm = (i & 1) != 0 ? null : c20987116xm;
        iLinkReplyResult = (i & 2) != 0 ? null : iLinkReplyResult;
        j = (i & 4) != 0 ? 0L : j;
        iLinkerMessage = (i & 8) != 0 ? null : iLinkerMessage;
        abstractC20957716t2 = (i & 16) != 0 ? null : abstractC20957716t2;
        this.LIZ = c20987116xm;
        this.LIZIZ = iLinkReplyResult;
        this.LIZJ = j;
        this.LIZLLL = iLinkerMessage;
        this.LJ = abstractC20957716t2;
    }
}
