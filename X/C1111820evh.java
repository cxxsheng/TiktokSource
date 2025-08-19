package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111820evh {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("btm")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("event")
    public final String LIZLLL;

    @SerializedName("delay")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1111820evh)) {
            return false;
        }
        C1111820evh c1111820evh = (C1111820evh) obj;
        return Intrinsics.areEqual(this.LIZ, c1111820evh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1111820evh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1111820evh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1111820evh.LIZLLL) && this.LJ == c1111820evh.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterFromItem(key=");
        sb.append(this.LIZ);
        sb.append(", btm=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", event=");
        sb.append(this.LIZLLL);
        sb.append(", delay=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1111820evh() {
        this(null, null, null, null, 0L);
    }

    public C1111820evh(String str, String str2, String str3, String str4, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = j;
    }
}
