package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505720Jlf {

    @SerializedName("capabilities")
    public final List<String> LIZ;

    @SerializedName("anchor_extra")
    public final C505690Jlc LIZIZ;

    @SerializedName("template_id")
    public final Long LIZJ;

    @SerializedName("origin_material_info")
    public final String LIZLLL;

    @SerializedName("campaign_key")
    public final String LJ;

    @SerializedName("request_source")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505720Jlf)) {
            return false;
        }
        C505720Jlf c505720Jlf = (C505720Jlf) obj;
        return Intrinsics.areEqual(this.LIZ, c505720Jlf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505720Jlf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505720Jlf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c505720Jlf.LIZLLL) && Intrinsics.areEqual(this.LJ, c505720Jlf.LJ) && this.LJFF == c505720Jlf.LJFF;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C505690Jlc c505690Jlc = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c505690Jlc == null ? 0 : c505690Jlc.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvShareIdReq(capabilities=");
        sb.append(this.LIZ);
        sb.append(", anchorExtra=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        sb.append(this.LIZJ);
        sb.append(", originMaterialInfo=");
        sb.append(this.LIZLLL);
        sb.append(", campaignKey=");
        sb.append(this.LJ);
        sb.append(", requestSource=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C505720Jlf() {
        this(null, null, null, null, null, 2);
    }

    public C505720Jlf(List<String> list, C505690Jlc c505690Jlc, Long l, String str, String str2, int i) {
        this.LIZ = list;
        this.LIZIZ = c505690Jlc;
        this.LIZJ = l;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i;
    }
}
