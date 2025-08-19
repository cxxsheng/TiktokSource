package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0FRM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRM {

    @SerializedName("tip_title")
    public String LIZ = "朋友关系升级";

    @SerializedName("tip_subtitle")
    public String LIZIZ = "成为朋友需要申请并通过验证。你可以添加互相关注的人。";

    @SerializedName("tip_max_shown_times")
    public int LIZJ = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("tip_image_light")
    public String LIZLLL = "https://p3.douyinpic.com/aweme-client-static-resource/mate_list_empty_image2.png~tplv-obj.image";

    @SerializedName("tip_image_dark")
    public String LJ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_list_empty_image_dark_3x.png~tplv-obj.image";

    @SerializedName("empty_text")
    public String LJFF = "暂无朋友";

    @SerializedName("empty_subtitle_text")
    public String LJI = "互相关注的人已迁移到「关注-互相关注」中";

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final void LJII() {
        this.LJI = "";
    }

    public final void LJIIIIZZ() {
        this.LJFF = "暂无朋友申请";
    }

    public final void LJIIIZ() {
        this.LJ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_list_empty_image_dark_3x.png~tplv-obj.image";
    }

    public final void LJIIJ() {
        this.LIZLLL = "https://p3.douyinpic.com/aweme-client-static-resource/mate_list_empty_image2.png~tplv-obj.image";
    }

    public final void LJIIJJI() {
        this.LIZJ = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LJIILIIL() {
        this.LIZ = "朋友关系升级";
    }

    public final void LJIIL(String str) {
        this.LIZIZ = str;
    }
}
