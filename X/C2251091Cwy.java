package X;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.1Cwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251091Cwy {

    @SerializedName("uid")
    public String LIZ;

    @SerializedName("nickname")
    public String LIZIZ;

    @SerializedName("avatar_thumb")
    public UrlModel LIZJ;

    @SerializedName("avatar_larger")
    public UrlModel LIZLLL;

    @SerializedName("avatar_168x168")
    public UrlModel LJ;

    @SerializedName("avatar_300x300")
    public UrlModel LJFF;

    @SerializedName("follow_status")
    public int LJI;

    @SerializedName("unique_id")
    public String LJII;

    @SerializedName("sec_uid")
    public String LJIIIIZZ;

    @SerializedName("remark_name")
    public String LJIIIZ;

    @SerializedName("follower_status")
    public int LJIIJ;

    @SerializedName("is_group_owner")
    public Boolean LJIIJJI;

    @SerializedName("online_status")
    public Integer LJIIL = 0;

    @SerializedName("friend_type")
    public Integer LJIILIIL;

    @SerializedName("linkmic_days")
    public Integer LJIILJJIL;

    public final UrlModel LIZ() {
        return this.LJFF;
    }

    public final UrlModel LIZIZ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final Integer LJI() {
        return this.LJIILIIL;
    }

    public final Integer LJII() {
        return this.LJIILJJIL;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Integer LJIIIZ() {
        return this.LJIIL;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final String LJIIL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILIIL() {
        return this.LIZ;
    }

    public final String LJIILJJIL() {
        return this.LJII;
    }

    public final String LJ() {
        if (this.LJI == 2) {
            return "mutual";
        }
        return "";
    }

    public final boolean LJIILL() {
        Integer num = this.LJIIL;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final String LJIIJ() {
        Integer num = this.LJIIL;
        if (num != null) {
            if (num.intValue() == 0) {
                return BuiltinFetcher.BUILTIN_DIR;
            }
            if (num.intValue() == 1) {
                return "online";
            }
            return "";
        }
        return "";
    }

    public final void LJIILLIIL(UrlModel urlModel) {
        this.LJ = urlModel;
    }

    public final void LJIIZILJ(UrlModel urlModel) {
        this.LJFF = urlModel;
    }

    public final void LJIJ(UrlModel urlModel) {
        this.LIZLLL = urlModel;
    }

    public final void LJIJI(UrlModel urlModel) {
        this.LIZJ = urlModel;
    }

    public final void LJIJJ(int i) {
        this.LJI = i;
    }

    public final void LJIJJLI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJJ(String str) {
        this.LIZ = str;
    }
}
