package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.10Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19282810Pf {

    @SerializedName("first_level_show")
    public boolean LIZ;

    @SerializedName("second_level_show")
    public boolean LIZIZ;

    @SerializedName("icon")
    public String LIZJ = "";

    @SerializedName("bubble_text")
    public String LIZLLL = "";

    @SerializedName("red_dot_text")
    public String LJ = "";

    @SerializedName("unread_collections_ids")
    public List<Long> LJFF = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("latest_update_time")
    public long LJI = -1;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final List<Long> LJ() {
        return this.LJFF;
    }
}
