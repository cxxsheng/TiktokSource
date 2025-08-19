package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W35, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W35 {

    @SerializedName("comment_panel_empty_text")
    public final String LIZ;

    @SerializedName("comment_panel_top_title")
    public final String LIZIZ;

    @SerializedName("comment_input_toast")
    public final String LIZJ;

    @SerializedName("collect_toast")
    public final String LIZLLL;

    @SerializedName("share_panel_subtitle")
    public final String LJ;

    @SerializedName("browse_record_desc")
    public final String LJFF;

    @SerializedName("browse_record_go_to_setting_text")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W35)) {
            return false;
        }
        C0W35 c0w35 = (C0W35) obj;
        return Intrinsics.areEqual(this.LIZ, c0w35.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w35.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0w35.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0w35.LIZLLL) && Intrinsics.areEqual(this.LJ, c0w35.LJ) && Intrinsics.areEqual(this.LJFF, c0w35.LJFF) && Intrinsics.areEqual(this.LJI, c0w35.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnMateInteractionConfig(commentPanelEmptyText=");
        sb.append(this.LIZ);
        sb.append(", commentPanelTopTitle=");
        sb.append(this.LIZIZ);
        sb.append(", commentInputToast=");
        sb.append(this.LIZJ);
        sb.append(", collectToast=");
        sb.append(this.LIZLLL);
        sb.append(", sharePanelSubtitle=");
        sb.append(this.LJ);
        sb.append(", browseRecordDesc=");
        sb.append(this.LJFF);
        sb.append(", browseRecordGoToSettingText=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C0W35() {
        this("成为朋友可以参与评论", "点赞（仅你和作者可见）", "成为朋友后可以发布评论", "当前内容不支持收藏", "的朋友才能查看本视频", "只展示部分浏览者，非朋友最多可查看 3 条{social_brand}", "前往设置");
    }

    public C0W35(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
