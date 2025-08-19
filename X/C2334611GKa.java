package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.ScopeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1GKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334611GKa {

    @SerializedName("contains_invalid_scope")
    public boolean LIZ;

    @SerializedName("authorized_scopes")
    public ArrayList<String> LIZJ;

    @SerializedName("cancel_scope_notice")
    public String LIZLLL;

    @SerializedName("scopes")
    public HashMap<String, ScopeInfo> LIZIZ = new HashMap<>();

    @SerializedName("template_text")
    public Map<String, String> LJ = MapsKt__MapsKt.emptyMap();

    public final ArrayList<String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final HashMap<String, ScopeInfo> LIZLLL() {
        return this.LIZIZ;
    }

    public final Map<String, String> LJ() {
        return this.LJ;
    }

    public final void LJFF(ArrayList<String> arrayList) {
        this.LIZJ = arrayList;
    }
}
