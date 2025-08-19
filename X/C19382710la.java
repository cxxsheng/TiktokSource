package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;

/* renamed from: X.10la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19382710la {

    @SerializedName("tab_name")
    public String LIZ = "{social_brand}";

    @SerializedName("story_shoot")
    public String LIZIZ = "拍{social_brand}";

    @SerializedName("my_tab_empty_title")
    public String LIZJ = "生活{social_brand}，仅你的朋友可见";

    @SerializedName("other_tab_empty_title")
    public String LIZLLL = "还没有{social_brand}作品";

    @SerializedName("other_tab_empty_subtitle")
    public String LJ = "%s发布的作品会显示在这里";

    @SerializedName("other_tab_lock_title")
    public String LJFF = "与 @%s 互相关注的朋友可查看{social_brand}";

    @SerializedName("my_tab_footer_title")
    public String LJI = "{social_brand}仅互关朋友可见";

    @SerializedName("my_tab_footer_title_v2")
    public String LJII = "";

    @SerializedName("other_tab_footer_title")
    public String LJIIIIZZ = "暂时没有更多了";

    @SerializedName("my_tab_tips_title")
    public String LJIIIZ = "{social_brand}专属空间，打造抖音新形象";

    public final String LIZ() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LJI);
    }

    public final String LIZJ() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LJIIIZ);
    }

    public final String LIZLLL() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LJ);
    }

    public final String LJFF() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LJFF);
    }

    public final String LJI() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LIZIZ);
    }

    public final String LJII() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LIZ);
    }
}
