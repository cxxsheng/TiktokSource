package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19VY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VY {

    @SerializedName("story24_tag_config")
    public C0W3Q LIZ;

    @SerializedName("story24_barrage_icon")
    public String LIZIZ;

    @SerializedName("story24_viewer_visitor_settings_text")
    public String LIZJ;

    @SerializedName("story24_viewed_text")
    public String LIZLLL;

    @SerializedName("story24_user_work_icon")
    public String LJ;

    @SerializedName("story24_fast_comment_delay")
    public Integer LJFF = 0;

    @SerializedName("story24_fast_comment_hint")
    public String LJI;

    @SerializedName("fast_reply_default_emojis_data")
    public C19VZ[] LJII;

    @SerializedName("story24_tab_config")
    public C19382710la LJIIIIZZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C19382710la LIZJ() {
        return this.LJIIIIZZ;
    }

    public final C0W3Q LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final void LJFF() {
        this.LIZIZ = "";
    }

    public final void LJIIIIZZ() {
        this.LJI = "评论回复...";
    }

    public final void LJIIIZ() {
        this.LJ = "";
    }

    public final void LJIIJJI() {
        this.LIZLLL = "%s 浏览";
    }

    public final void LJIIL() {
        this.LIZJ = "\n“密友时刻”及“日常”类型内容的浏览记录不受本开关影响，你可以知道谁看过你，对方也会知道你看过他们。";
    }

    public final void LJI(Integer num) {
        this.LJFF = num;
    }

    public final void LJII(C19VZ[] c19vzArr) {
        this.LJII = c19vzArr;
    }

    public final void LJIIJ(C0W3Q c0w3q) {
        this.LIZ = c0w3q;
    }
}
