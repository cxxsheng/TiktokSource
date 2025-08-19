package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278441Dzz {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("payload")
    public final String LIZIZ;

    @SerializedName("msg_id")
    public final String LIZJ;

    @SerializedName("resp_for")
    public final String LIZLLL;

    @SerializedName("msg_idx")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2278441Dzz)) {
            return false;
        }
        C2278441Dzz c2278441Dzz = (C2278441Dzz) obj;
        return this.LIZ == c2278441Dzz.LIZ && Intrinsics.areEqual(this.LIZIZ, c2278441Dzz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2278441Dzz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2278441Dzz.LIZLLL) && this.LJ == c2278441Dzz.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMsg(type=");
        sb.append(this.LIZ);
        sb.append(", payload=");
        sb.append(this.LIZIZ);
        sb.append(", msgId=");
        sb.append(this.LIZJ);
        sb.append(", reqMsgId=");
        sb.append(this.LIZLLL);
        sb.append(", msgIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C2278441Dzz() {
        this(0, null, null, null, 0L);
    }

    public C2278441Dzz(int i, String str, String str2, String str3, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
    }
}
