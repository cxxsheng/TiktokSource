package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.1DBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255851DBc {

    @SerializedName("title_story")
    public String LIZ;

    @SerializedName("title_moment")
    public String LIZIZ;

    @SerializedName("mate")
    public C2255951DBm LIZJ;

    @SerializedName("mate_moment")
    public C2255951DBm LIZLLL;

    @SerializedName("private")
    public C2255951DBm LJ;

    @SerializedName("close_friend")
    public C2255951DBm LJFF;

    @SerializedName("part_not_see")
    public C2255951DBm LJI;

    @SerializedName("advance_settings")
    public C2255951DBm LJII;

    @SerializedName("story_settings")
    public C2255951DBm LJIIIIZZ;

    @SerializedName("mate_list_title")
    public String LJIIIZ;

    public final C2255951DBm LIZ() {
        return this.LJII;
    }

    public final C2255951DBm LIZIZ() {
        return this.LJFF;
    }

    public final C2255951DBm LIZJ() {
        return this.LIZJ;
    }

    public final C2255951DBm LIZLLL() {
        return this.LIZLLL;
    }

    public final C2255951DBm LJ() {
        return this.LJI;
    }

    public final C2255951DBm LJFF() {
        return this.LJ;
    }

    public final C2255951DBm LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        BrandService brandService = BrandService.INSTANCE;
        String str = this.LIZIZ;
        brandService.getClass();
        return brandService.getString(str, BrandService.LIZIZ);
    }

    public final String LJIIIIZZ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }
}
