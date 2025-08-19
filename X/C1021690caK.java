package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.touch.DelayRequestType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021690caK {
    public final String LIZ;
    public final long LIZIZ;
    public final C1013470cN4 LIZJ;
    public final DelayRequestType LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021690caK)) {
            return false;
        }
        C1021690caK c1021690caK = (C1021690caK) obj;
        return Intrinsics.areEqual(this.LIZ, c1021690caK.LIZ) && this.LIZIZ == c1021690caK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1021690caK.LIZJ) && this.LIZLLL == c1021690caK.LIZLLL && this.LJ == c1021690caK.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C1013470cN4 c1013470cN4 = this.LIZJ;
        int iHashCode2 = (((i + (c1013470cN4 != null ? c1013470cN4.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31;
        long j2 = this.LJ;
        return iHashCode2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelayRequestExtraMessage(tabId=");
        sb.append(this.LIZ);
        sb.append(", triggerStartTime=");
        sb.append(this.LIZIZ);
        sb.append(", originRequestExtra=");
        sb.append(this.LIZJ);
        sb.append(", from=");
        sb.append(this.LIZLLL);
        sb.append(", joinQueueTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1021690caK(String str, long j, C1013470cN4 c1013470cN4, DelayRequestType from, long j2) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = c1013470cN4;
        this.LIZLLL = from;
        this.LJ = j2;
    }
}
