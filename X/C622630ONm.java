package X;

import com.bytedance.android.ec.model.response.BannerInfo;
import com.bytedance.android.ec.model.response.PromotionExtendType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0ONm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622630ONm {

    @SerializedName("extend_type")
    public PromotionExtendType LIZ;

    @SerializedName("background")
    public String LIZIZ;

    @SerializedName("left_icon")
    public String LIZJ;

    @SerializedName("left_images")
    public List<C298660BgT> LIZLLL;

    @SerializedName("right_texts")
    public List<C298670BgU> LJ;

    @SerializedName("right_icon")
    public String LJFF;

    @SerializedName("action")
    public C0A42 LJI;

    @SerializedName("track")
    public C0OJZ LJII;

    @SerializedName("btm")
    public final String LJIIIIZZ;

    @SerializedName("banner_info")
    public BannerInfo LJIIIZ;

    public final void LJIIJ() {
        this.LJIIIZ = null;
    }

    public final C0A42 LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final BannerInfo LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final PromotionExtendType LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final List<C298660BgT> LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final List<C298670BgU> LJIIIIZZ() {
        return this.LJ;
    }

    public final C0OJZ LJIIIZ() {
        return this.LJII;
    }
}
