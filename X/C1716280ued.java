package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;

@Deprecated(message = "业务侧已下线")
/* renamed from: X.0ued, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716280ued {

    @SerializedName("has_urged")
    public final boolean LIZJ;

    @SerializedName("banner_info")
    public final C02I8 LIZLLL;

    @SerializedName("im_group_urge_style")
    public final int LJ;

    @SerializedName("new_im_group_urge_style")
    public final int LJFF;

    @SerializedName("urge_type")
    public final int LJI;

    @SerializedName("status")
    public final Integer LIZ = 0;

    @SerializedName("urged_user_count")
    public final Integer LIZIZ = 0;

    @SerializedName("urge_text")
    public final String LJII = "";

    @SerializedName("education_bubble_text")
    public final String LJIIIIZZ = "";

    @SerializedName("bubble_text")
    public final String LJIIIZ = "";

    public final C02I8 LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final Integer LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status ");
        sb.append(this.LIZ);
        sb.append(" count  ");
        sb.append(this.LIZIZ);
        sb.append("  hasSelfUrge ");
        sb.append(this.LIZJ);
        sb.append(" bannerInfo  ");
        sb.append(this.LIZLLL);
        sb.append(" expValue ");
        sb.append(this.LJ);
        sb.append("urge_text ");
        sb.append(this.LJII);
        sb.append(" urge_type ");
        sb.append(this.LJI);
        sb.append(" im_group_urge_style_group_owner ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
