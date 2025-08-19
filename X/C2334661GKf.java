package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.Comment;
import com.ss.android.ugc.aweme.openplatform.entity.UserData;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1GKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334661GKf {

    @SerializedName("user_data")
    public UserData LIZ;

    @SerializedName("client_info")
    public C2334621GKb LIZIZ;

    @SerializedName("microapp_theme")
    public Integer LIZJ;

    @SerializedName("scope_info")
    public C2334611GKa LIZLLL;

    @SerializedName("scope_level_info")
    public C2334671GKg LJ;

    @SerializedName("protocol_info")
    public C1GKX LJFF;

    @SerializedName("comment_info")
    public Comment LJI;

    @SerializedName("tips")
    public String LJII;

    @SerializedName("relation_infos")
    public List<C2334831GKw> LJIIIIZZ = new ArrayList();

    @SerializedName("bind_infos")
    public List<C1GL1> LJIIIZ;

    @SerializedName("risk_info")
    public C2334741GKn LJIIJ;

    @SerializedName("auth_token")
    public String LJIIJJI;

    @SerializedName("follow_infos")
    public C1GKU LJIIL;

    @SerializedName("union_auth_infos")
    public C0JBI LJIILIIL;

    @SerializedName("custom_auth_style_infos")
    public C407730Fs0 LJIILJJIL;

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final List<C1GL1> LIZIZ() {
        return this.LJIIIZ;
    }

    public final C2334621GKb LIZJ() {
        return this.LIZIZ;
    }

    public final Comment LIZLLL() {
        return this.LJI;
    }

    public final C1GKU LJ() {
        return this.LJIIL;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final C1GKX LJI() {
        return this.LJFF;
    }

    public final List<C2334831GKw> LJII() {
        return this.LJIIIIZZ;
    }

    public final C2334741GKn LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final C2334611GKa LJIIIZ() {
        return this.LIZLLL;
    }

    public final C2334671GKg LJIIJ() {
        return this.LJ;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final UserData LJIIL() {
        return this.LIZ;
    }
}
