package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19282610Pd {
    public ProfileDotBusiness LIZJ;

    @SerializedName("first_level_show")
    public boolean LIZLLL;

    @SerializedName("second_level_show")
    public boolean LJ;

    @SerializedName("red_dot_category")
    public int LJIIIZ;

    @SerializedName("bubble_action")
    public int LJIIJ;

    @SerializedName("cycle_interval")
    public Long LJIILIIL;
    public CollectionType LIZ = CollectionType.UnSupport;
    public String LIZIZ = "";

    @SerializedName("bubble_icon")
    public String LJFF = "";

    @SerializedName("bubble_text")
    public String LJI = "";

    @SerializedName("red_dot_text")
    public String LJII = "";

    @SerializedName("bubble_id")
    public String LJIIIIZZ = "";

    @SerializedName("force_insert_list")
    public String LJIIJJI = "";

    @SerializedName("object_svr_data")
    public String LJIIL = "";

    @SerializedName("cycle_item_list")
    public String LJIILJJIL = "";

    public final void LJIILIIL() {
        this.LJIIJ = 2;
    }

    public final void LJIILLIIL() {
        this.LIZLLL = false;
    }

    public final void LJIIZILJ() {
        this.LJ = false;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final Long LJFF() {
        return this.LJIILIIL;
    }

    public final String LJI() {
        return this.LJIILJJIL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIJ() {
        return this.LJ;
    }

    public final String LJIIJJI() {
        return this.LJIIL;
    }

    public final int LJIIL() {
        return this.LJIIIZ;
    }

    public final void LJIILJJIL() {
        this.LJI = "#remove#";
    }

    public final void LJIILL() {
        this.LJII = "#remove#";
    }

    public final void LJIJ(int i) {
        this.LJIIIZ = i;
    }

    public final JSONObject LIZ(C19282610Pd c19282610Pd) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bubble", this);
        String str2 = null;
        if (c19282610Pd != null) {
            str = c19282610Pd.LJIIIIZZ;
        } else {
            str = null;
        }
        jSONObject.put("old_bubble_id", str);
        if (c19282610Pd != null) {
            str2 = c19282610Pd.LJIIL;
        }
        jSONObject.put("old_object_svr_data", str2);
        return jSONObject;
    }
}
