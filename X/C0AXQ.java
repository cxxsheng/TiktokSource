package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXQ {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("position")
    public final int LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("jump_url_tpl")
    public final String LIZLLL;

    @SerializedName("tag")
    public final String LJ;
    public transient Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AXQ)) {
            return false;
        }
        C0AXQ c0axq = (C0AXQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0axq.LIZ) && this.LIZIZ == c0axq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0axq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0axq.LIZLLL) && Intrinsics.areEqual(this.LJ, c0axq.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseToastInfo(type=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C0AXQ() {
        this(0, 0, null, null, null);
    }

    public C0AXQ(Integer num, int i, String str, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
