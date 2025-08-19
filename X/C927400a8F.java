package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0a8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927400a8F {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("event_type_list")
    public List<String> LIZIZ;

    @SerializedName("delay_stop_room")
    public boolean LIZJ;

    @SerializedName("disable_frame_view_first_enter")
    public boolean LIZLLL;

    @SerializedName("fix_cover_jump")
    public boolean LJ;

    @SerializedName("remove_below_cover")
    public boolean LJFF;

    public final void LJI() {
        this.LJ = true;
    }

    public final void LJII() {
        this.LIZ = true;
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }
}
