package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695530u7A {

    @SerializedName("send_award_config_list")
    public List<C1695410u6y> LIZ;

    @SerializedName("ui_config")
    public C1695570u7E LIZIZ;

    @SerializedName("ad_award_key")
    public String LIZJ;

    @SerializedName("req_id")
    public String LIZLLL;

    @SerializedName("record_id")
    public String LJ;
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695530u7A)) {
            return false;
        }
        C1695530u7A c1695530u7A = (C1695530u7A) obj;
        return Intrinsics.areEqual(this.LIZ, c1695530u7A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695530u7A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1695530u7A.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1695530u7A.LIZLLL) && Intrinsics.areEqual(this.LJ, c1695530u7A.LJ) && Intrinsics.areEqual(this.LJFF, c1695530u7A.LJFF);
    }

    public final int hashCode() {
        List<C1695410u6y> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1695570u7E c1695570u7E = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1695570u7E == null ? 0 : c1695570u7E.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJFF;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendAwardConfig(list=");
        sb.append(this.LIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZIZ);
        sb.append(", adAwardKey=");
        sb.append(this.LIZJ);
        sb.append(", reqId=");
        sb.append(this.LIZLLL);
        sb.append(", recordID=");
        sb.append(this.LJ);
        sb.append(", cursor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<C1695410u6y> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final C1695570u7E LJ() {
        return this.LIZIZ;
    }

    public C1695530u7A() {
        this(null, null, null, null, null, 0L);
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(List<C1695410u6y> list) {
        this.LIZ = list;
    }

    public final void LJII(C1695570u7E c1695570u7E) {
        this.LIZIZ = c1695570u7E;
    }

    public C1695530u7A(List<C1695410u6y> list, C1695570u7E c1695570u7E, String str, String str2, String str3, Long l) {
        this.LIZ = list;
        this.LIZIZ = c1695570u7E;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = l;
    }
}
