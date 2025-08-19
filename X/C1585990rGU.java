package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0rGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585990rGU {

    @SerializedName("enable_comment_gift_guide")
    public boolean LIZ;

    @SerializedName("max_display_time_pre_day")
    public int LIZIZ = 5;

    @SerializedName("max_no_tap_time")
    public int LIZJ = 100;

    @SerializedName("gift_price_range")
    public List<Integer> LIZLLL = new ArrayList(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 100, 1000}));

    @SerializedName("gift_guide_bg_list")
    public List<String> LJ = new ArrayList();

    @SerializedName("gift_guide_anim_list")
    public List<String> LJFF = new ArrayList();

    public final boolean LIZ() {
        return this.LIZ;
    }
}
