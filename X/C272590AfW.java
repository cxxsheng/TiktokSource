package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0AfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272590AfW {

    @SerializedName("auto_slide")
    public boolean LIZ;

    @SerializedName("auto_fetch")
    public boolean LIZIZ;

    @SerializedName("shun_drag")
    public boolean LJFF;

    @SerializedName("check_frame")
    public boolean LJI;

    @SerializedName("loading_distance")
    public int LIZJ = 60;

    @SerializedName("slide_offset")
    public int LIZLLL = 60;

    @SerializedName("slide_velocity")
    public int LJ = 180;

    @SerializedName("support_entrances")
    public List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot_live_cell", "homepage_hot_video_head"});

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final List<String> LJII() {
        return this.LJII;
    }
}
