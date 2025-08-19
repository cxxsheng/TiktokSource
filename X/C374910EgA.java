package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.0EgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374910EgA extends C371790Eb8 {

    @SerializedName("user_list")
    public List<? extends User> LJ;

    @SerializedName("min_cursor")
    public long LJFF;

    @SerializedName("total_count")
    public long LJI;

    @SerializedName("insert_collect_canceled")
    public int LJII;

    public final List<User> LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LJI;
    }

    public final void LJIIIIZZ(List<? extends User> list) {
        this.LJ = list;
    }
}
