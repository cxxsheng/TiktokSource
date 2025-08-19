package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908560Zdr {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_wormhole_check")
    public boolean LIZIZ;

    @SerializedName("limit_consumed_quantity")
    public int LJ;

    @SerializedName("enable_strategy_platform_check")
    public boolean LJIIIIZZ;

    @SerializedName("good_net_grade")
    public ArrayList<Integer> LJIIIZ;

    @SerializedName("enable_no_stream_check_scene")
    public List<String> LJIIJ;

    @SerializedName("enable_hot_update")
    public boolean LJIIJJI;

    @SerializedName("wormhole_check_duration")
    public long LIZJ = 5000;

    @SerializedName("net_check_position")
    public int LIZLLL = 1;

    @SerializedName("enable_first_check")
    public boolean LJFF = true;

    @SerializedName("enable_decline_check")
    public boolean LJI = true;

    @SerializedName("enable_weak_net_grade")
    public String LJII = ProfileManager.VERSION;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final ArrayList<Integer> LJII() {
        return this.LJIIIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIJ;
    }

    public final int LJIIJ() {
        return this.LIZLLL;
    }

    public final long LJIIJJI() {
        return this.LIZJ;
    }

    public C908560Zdr() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 8}));
        this.LJIIIZ = arrayList;
        this.LJIIJ = new ArrayList();
    }
}
