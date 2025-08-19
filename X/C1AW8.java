package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1AW8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AW8 {

    @SerializedName("total_count")
    public final long LIZ;

    @SerializedName("cursor")
    public final String LIZIZ;

    @SerializedName("has_more")
    public final boolean LIZJ;

    @SerializedName("item_record_token")
    public final String LIZLLL;

    @SerializedName("user_list")
    public final List<C1AW2> LJ;

    @SerializedName("gift_top_info")
    public final C21054086n LJFF;

    @SerializedName("gift_bottom_info")
    public final C19872212iL LJI;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final List<C1AW2> LJ() {
        return this.LJ;
    }

    public C1AW8() {
        this(0L, null, false, null, null, null, null);
    }

    public C1AW8(long j, String str, boolean z, String str2, List<C1AW2> list, C21054086n c21054086n, C19872212iL c19872212iL) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = list;
        this.LJFF = c21054086n;
        this.LJI = c19872212iL;
    }
}
