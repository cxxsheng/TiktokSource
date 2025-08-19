package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IPF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPF {

    @SerializedName("tag")
    public final C0IPG<String> LIZ;

    @SerializedName("sub_tag")
    public final C0IPG<String> LIZIZ;

    @SerializedName("event_type")
    public final String LIZJ;

    @SerializedName("prime_index")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0IPF)) {
            return false;
        }
        C0IPF c0ipf = (C0IPF) obj;
        return Intrinsics.areEqual(this.LIZ, c0ipf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ipf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ipf.LIZJ) && this.LIZLLL == c0ipf.LIZLLL;
    }

    public final int hashCode() {
        C0IPG<String> c0ipg = this.LIZ;
        int iHashCode = (c0ipg == null ? 0 : c0ipg.hashCode()) * 31;
        C0IPG<String> c0ipg2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0ipg2 == null ? 0 : c0ipg2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrosstalkMappingRecord(tag=");
        sb.append(this.LIZ);
        sb.append(", subTag=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", primeNumber=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final C0IPG<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final C0IPG<String> LIZJ() {
        return this.LIZ;
    }

    public C0IPF() {
        this(null, null, null, 0L);
    }

    public C0IPF(C0IPG<String> c0ipg, C0IPG<String> c0ipg2, String str, long j) {
        this.LIZ = c0ipg;
        this.LIZIZ = c0ipg2;
        this.LIZJ = str;
        this.LIZLLL = j;
    }
}
