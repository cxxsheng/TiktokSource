package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306160jz9 {

    @SerializedName("use_out_model")
    public Boolean LIZ;

    @SerializedName("aid")
    public String LIZIZ;

    @SerializedName("slide_has_profile_page")
    public Boolean LIZJ;

    @SerializedName("load_more_text")
    public String LIZLLL;

    @SerializedName("panel_type")
    public Integer LJ;

    @SerializedName("enter_from")
    public String LJFF;

    @SerializedName("extra_mob")
    public MobParams LJI;

    @SerializedName("detail_feed_enable_load_more")
    public Boolean LJII;

    @SerializedName("enter_quality_session_id")
    public String LJIIIIZZ;
    public C1306180jzB LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1306160jz9)) {
            return false;
        }
        C1306160jz9 c1306160jz9 = (C1306160jz9) obj;
        return Intrinsics.areEqual(this.LIZ, c1306160jz9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1306160jz9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1306160jz9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1306160jz9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1306160jz9.LJ) && Intrinsics.areEqual(this.LJFF, c1306160jz9.LJFF) && Intrinsics.areEqual(this.LJI, c1306160jz9.LJI) && Intrinsics.areEqual(this.LJII, c1306160jz9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1306160jz9.LJIIIIZZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MobParams mobParams = this.LJI;
        int iHashCode7 = (iHashCode6 + (mobParams == null ? 0 : mobParams.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenDetailFeedSchemaParam(useOutModel=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", slideHasProfilePage=");
        sb.append(this.LIZJ);
        sb.append(", loadMoreText=");
        sb.append(this.LIZLLL);
        sb.append(", panelType=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", mobParams=");
        sb.append(this.LJI);
        sb.append(", enableLoadMore=");
        sb.append(this.LJII);
        sb.append(", enterQualitySessionId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final MobParams LJ() {
        return this.LJI;
    }

    public final Integer LJII() {
        return this.LJ;
    }

    public final Boolean LJIIIZ() {
        return this.LIZJ;
    }

    public C1306160jz9() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final int LJIIIIZZ() {
        Integer num = this.LJ;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final C1306180jzB LJIIJ() {
        C1306180jzB c1306180jzB = this.LJIIIZ;
        if (c1306180jzB == null) {
            C1306180jzB c1306180jzB2 = new C1306180jzB();
            this.LJIIIZ = c1306180jzB2;
            return c1306180jzB2;
        }
        return c1306180jzB;
    }

    public final boolean LJIIJJI() {
        boolean z;
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final MobParams LJFF() {
        MobParams mobParams = this.LJI;
        if (mobParams == null) {
            String str = this.LJFF;
            if (str == null) {
                str = "";
            }
            mobParams = new MobParams(str, new HashMap(), new HashMap());
        }
        return mobParams;
    }

    public final String LJI() {
        HashMap<String, String> qualityMob;
        String str;
        MobParams mobParams = this.LJI;
        if (mobParams == null || (qualityMob = mobParams.getQualityMob()) == null || (str = qualityMob.get("video_sub_tag")) == null) {
            return "unknown";
        }
        return str;
    }

    public final void LJIIL(String str) {
        this.LIZIZ = str;
    }

    public final void LJIILIIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIILL(MobParams mobParams) {
        this.LJI = mobParams;
    }

    public final void LJIILLIIL(Integer num) {
        this.LJ = num;
    }

    public final void LJIIZILJ(Boolean bool) {
        this.LIZ = bool;
    }

    public C1306160jz9(Boolean bool, String str, Boolean bool2, String str2, @TeenPanelType Integer num, String str3, MobParams mobParams, Boolean bool3, String str4) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = bool2;
        this.LIZLLL = str2;
        this.LJ = num;
        this.LJFF = str3;
        this.LJI = mobParams;
        this.LJII = bool3;
        this.LJIIIIZZ = str4;
    }
}
