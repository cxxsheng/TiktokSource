package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0gLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166280gLX {

    @SerializedName("sug_session_id")
    public final String LIZ;

    @SerializedName("sug_after_search")
    public final int LIZIZ;

    @SerializedName("is_sug_from_result")
    public boolean LIZJ;

    @SerializedName("last_search_query")
    public final List<C1166300gLZ> LIZLLL;

    @SerializedName("search_poi_info")
    public final String LJ;

    @SerializedName("cursor_pos")
    public int LJFF;

    @SerializedName("last_prefix")
    public final List<C1166300gLZ> LJI;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1166300gLZ> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1166300gLZ> LIZJ() {
        return this.LJI;
    }

    public C1166280gLX() {
        this("", 0, false, new ArrayList(), "");
        throw new RuntimeException("You should not call this constructor!");
    }

    public final void LIZLLL(int i) {
        this.LJFF = i;
    }

    public final void LJ(boolean z) {
        this.LIZJ = z;
    }

    public C1166280gLX(String str, int i, boolean z, List<C1166300gLZ> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = list;
        this.LJ = str2;
        this.LJI = new ArrayList();
    }
}
