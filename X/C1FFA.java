package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.List;

/* renamed from: X.1FFA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFA {

    @SerializedName("page_key")
    public String LIZ;

    @SerializedName("url_path")
    public String LIZIZ;

    @SerializedName("adapter_light_mode")
    public Boolean LIZLLL;

    @SerializedName("enable_cache")
    public Boolean LJ;

    @SerializedName("badge_array")
    public List<C1FF6> LJFF;

    @SerializedName("bubble_array")
    public List<C1120910fAM> LJI;

    @SerializedName("lottie_array")
    public List<C2307771FEu> LJII;

    @SerializedName("refer_string")
    public String LIZJ = "";

    @SerializedName("pad_long_video_tab_exp")
    public int LJIIIIZZ = IPadCommonServiceDelegate.INSTANCE.isPad() ? 1 : 0;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final List<C1120910fAM> LIZIZ() {
        return this.LJI;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final List<C2307771FEu> LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final List<C1FF6> LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.LIZLLL = bool;
    }
}
