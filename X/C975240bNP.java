package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0bNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975240bNP {

    @SerializedName("groupon_feeds_request_method")
    public String LIZ;

    @SerializedName("life_supported_refresh_feeds_scene_list")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 9, 10});

    @SerializedName("outer_effected_duration_scroll_threshold")
    public Integer LIZJ;

    @SerializedName("can_pre_init_client_ai_sdk")
    public Boolean LIZLLL;

    @SerializedName("use_realtime_action_memory_cache")
    public Boolean LJ;

    @SerializedName("feed_passive_auto_fresh_frequency")
    public Integer LJFF;

    @SerializedName("show_record_max_length")
    public Integer LJI;

    @SerializedName("click_record_max_length")
    public Integer LJII;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LJII;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final List<Integer> LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public C975240bNP() {
        Boolean bool = Boolean.TRUE;
        this.LIZLLL = bool;
        this.LJ = bool;
        this.LJI = 1000;
    }
}
