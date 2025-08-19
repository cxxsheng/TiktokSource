package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0QCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670810QCu {

    @SerializedName("total_switch")
    public boolean LIZ;

    @SerializedName("smooth_view_mock")
    public boolean LIZJ;

    @SerializedName("smooth_close")
    public boolean LIZLLL;

    @SerializedName("feed_sei_opt_scene")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("remove_frame_view_mock_when_pause")
    public boolean LJ = true;

    @SerializedName("remove_frame_view_mock_time_out")
    public long LJFF = 10;

    @SerializedName("link_uikit_show_time_out")
    public long LJI = 12;

    public final long LIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(int i) {
        List<Integer> list;
        if (!this.LIZ || (list = this.LIZIZ) == null || !list.contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }
}
