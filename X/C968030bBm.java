package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968030bBm {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("card_type")
    public final Integer LIZJ;

    @SerializedName("hit_font_scale_exp")
    public final int LIZLLL;

    @SerializedName("support_tab_id")
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968030bBm)) {
            return false;
        }
        C968030bBm c968030bBm = (C968030bBm) obj;
        return Intrinsics.areEqual(this.LIZ, c968030bBm.LIZ) && this.LIZIZ == c968030bBm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c968030bBm.LIZJ) && this.LIZLLL == c968030bBm.LIZLLL && Intrinsics.areEqual(this.LJ, c968030bBm.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31;
        List<String> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfig(url=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ);
        sb.append(", hitFontScaleExp=");
        sb.append(this.LIZLLL);
        sb.append(", supportTabIds=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C968030bBm() {
        this(null, 0, null, 0, null);
    }

    public C968030bBm(String str, int i, Integer num, int i2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = i2;
        this.LJ = list;
    }
}
