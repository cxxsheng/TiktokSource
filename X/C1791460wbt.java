package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.ScopeInfo;
import java.util.HashMap;

/* renamed from: X.0wbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791460wbt {

    @SerializedName("open")
    public final boolean LIZ;

    @SerializedName("check_cj_container")
    public final boolean LIZIZ;

    @SerializedName("clientkey_config")
    public HashMap<String, C14QN> LIZJ;

    @SerializedName("local_scopes_info")
    public HashMap<String, ScopeInfo> LIZLLL;

    @SerializedName("local_scope_validity_period")
    public int LJ = 259200;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final HashMap<String, C14QN> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final HashMap<String, ScopeInfo> LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }
}
