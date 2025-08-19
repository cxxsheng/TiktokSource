package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0rGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586000rGV {

    @SerializedName("max_display_time_pre_day")
    public int LIZ = 5;

    @SerializedName("max_no_tap_time")
    public int LIZIZ = 100;

    @SerializedName("gift_price_range")
    public List<Integer> LIZJ = new ArrayList(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 100, 1000}));

    @SerializedName("gift_guide_bg_list")
    public List<String> LIZLLL = new ArrayList();

    @SerializedName("gift_guide_anim_list")
    public List<String> LJ = new ArrayList();

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }
}
