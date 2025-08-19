package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ubm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779870Ubm {

    @SerializedName("act_sub_title")
    public String LIZ;

    @SerializedName("act_id")
    public String LIZIZ;

    @SerializedName("act_schema")
    public String LIZJ;

    @SerializedName("act_tab_list")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779870Ubm)) {
            return false;
        }
        C779870Ubm c779870Ubm = (C779870Ubm) obj;
        return Intrinsics.areEqual(this.LIZ, c779870Ubm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779870Ubm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c779870Ubm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c779870Ubm.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXProfileCardData(actSubtitle=");
        sb.append(this.LIZ);
        sb.append(", actId=");
        sb.append(this.LIZIZ);
        sb.append(", actSchema=");
        sb.append(this.LIZJ);
        sb.append(", actTabList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C779870Ubm() {
        this(null, null, null, new ArrayList());
    }

    public C779870Ubm(String str, String str2, String str3, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
    }
}
