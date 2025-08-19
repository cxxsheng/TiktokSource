package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0gLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166290gLY {

    @SerializedName("sug_session_id")
    public final String LIZ;

    @SerializedName("sug_after_search")
    public final int LIZIZ;

    @SerializedName("is_sug_from_result")
    public boolean LIZJ;

    @SerializedName("last_search_query")
    public final List<C1166310gLa> LIZLLL;

    @SerializedName("cursor_pos")
    public int LJ;

    @SerializedName("last_prefix")
    public final List<C1166310gLa> LJFF;

    public final void LJ() {
        this.LIZJ = true;
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1166310gLa> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1166310gLa> LIZJ() {
        return this.LJFF;
    }

    public C1166290gLY() {
        this("", 0, false, new ArrayList());
        throw new RuntimeException("You should not call this constructor!");
    }

    public final void LIZLLL(int i) {
        this.LJ = i;
    }

    public C1166290gLY(String str, int i, boolean z, List<C1166310gLa> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = list;
        this.LJFF = new ArrayList();
    }
}
