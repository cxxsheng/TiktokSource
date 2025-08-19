package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E00, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E00 {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("payload")
    public final String LIZIZ;

    @SerializedName("msg_id")
    public final String LIZJ;

    @SerializedName("resp_for")
    public final String LIZLLL;

    @SerializedName("msg_idx")
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1E00)) {
            return false;
        }
        C1E00 c1e00 = (C1E00) obj;
        return this.LIZ == c1e00.LIZ && Intrinsics.areEqual(this.LIZIZ, c1e00.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1e00.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1e00.LIZLLL) && Intrinsics.areEqual(this.LJ, c1e00.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveXplayMsg(type=");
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
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1E00() {
        this(0, null, null, null, 0L);
    }

    public C1E00(int i, String str, String str2, String str3, Long l) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
    }
}
