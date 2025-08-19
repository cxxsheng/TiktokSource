package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HOC {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("share_panel_title")
    public final String LIZIZ;

    @SerializedName("comment_lpp_title")
    public final String LIZJ;

    @SerializedName("screen_shot_share_panel_title")
    public final String LIZLLL;

    @SerializedName("postscript_edit_hint")
    public final String LJ;

    @SerializedName("vertical_select_panel_title")
    public final String LJFF;

    @SerializedName("airplane_btn_text")
    public final String LJI;

    @SerializedName("live_long_press_select_panel_title")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HOC)) {
            return false;
        }
        C1HOC c1hoc = (C1HOC) obj;
        return Intrinsics.areEqual(this.LIZ, c1hoc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1hoc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1hoc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1hoc.LIZLLL) && Intrinsics.areEqual(this.LJ, c1hoc.LJ) && Intrinsics.areEqual(this.LJFF, c1hoc.LJFF) && Intrinsics.areEqual(this.LJI, c1hoc.LJI) && Intrinsics.areEqual(this.LJII, c1hoc.LJII);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSharePanelTextConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", sharePanelTitle=");
        sb.append(this.LIZIZ);
        sb.append(", commentLPPTittle=");
        sb.append(this.LIZJ);
        sb.append(", screenshotSharePanelTitle=");
        sb.append(this.LIZLLL);
        sb.append(", postscriptHint=");
        sb.append(this.LJ);
        sb.append(", verticalPanelTitle=");
        sb.append(this.LJFF);
        sb.append(", airplaneBtnText=");
        sb.append(this.LJI);
        sb.append(", liveLPPTitle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C1HOC() {
        this(Boolean.FALSE, "分享给", "分享评论给", "分享截图给", "分享此刻的想法", "我的关注", "私信", "互关的人");
    }

    public C1HOC(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
    }
}
