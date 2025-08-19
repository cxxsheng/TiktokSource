package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215120hcJ {

    @SerializedName("cmd_id")
    public final String LIZ;

    @SerializedName("cmd_code")
    public final Integer LIZIZ;

    @SerializedName("create_at")
    public final Long LIZJ;

    @SerializedName("expire_at")
    public final Long LIZLLL;

    @SerializedName("cmd_content")
    public final C1215140hcL LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1215120hcJ)) {
            return false;
        }
        C1215120hcJ c1215120hcJ = (C1215120hcJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1215120hcJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1215120hcJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1215120hcJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1215120hcJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1215120hcJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        C1215140hcL c1215140hcL = this.LJ;
        return iHashCode4 + (c1215140hcL != null ? c1215140hcL.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Command(cmdId=");
        sb.append(this.LIZ);
        sb.append(", cmdCode=");
        sb.append(this.LIZIZ);
        sb.append(", createAt=");
        sb.append(this.LIZJ);
        sb.append(", expireAt=");
        sb.append(this.LIZLLL);
        sb.append(", cmdContent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final C1215140hcL LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public C1215120hcJ() {
        this(null, null, null, null, null);
    }

    public C1215120hcJ(String str, Integer num, Long l, Long l2, C1215140hcL c1215140hcL) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = c1215140hcL;
    }
}
