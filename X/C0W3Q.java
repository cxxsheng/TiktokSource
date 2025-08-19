package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.0W3Q, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3Q {

    @SerializedName("story_tag_text")
    public String LIZ = "{social_brand}";

    @SerializedName("story_tag_icon")
    public String LIZIZ = "";

    @SerializedName("story_tag_bg_color_android")
    public String LIZJ = "#3315D965";

    @SerializedName("story_tag_close_friend_bg_color_android")
    public String LIZLLL = "#579561FF";

    @SerializedName("story_tag_text_color_android")
    public String LJ = "#15D965";

    @SerializedName("story_tag_close_friend_text_color_android")
    public String LJFF = "#E4D6FF";

    @SerializedName("story_tag_icon_width")
    public Integer LJI = 0;

    @SerializedName("story_tag_icon_height")
    public Integer LJII = 0;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }
}
