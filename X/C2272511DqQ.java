package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1DqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272511DqQ {

    @SerializedName("delay")
    public final long LIZ;

    @SerializedName("log_enable")
    public final Boolean LIZIZ;

    @SerializedName("widget_enable")
    public final Boolean LIZJ;

    @SerializedName("widget_context_fix")
    public final Boolean LIZLLL;

    @SerializedName("frag_create_record")
    public final Boolean LJ;

    @SerializedName("frag_valid_cnt")
    public final int LJFF;

    @SerializedName("frag_valid_time")
    public final long LJI;

    @SerializedName("fragment_enable")
    public final Boolean LJII;

    @SerializedName(MicroConstants.Key.VERSION)
    public final int LJIIIIZZ;

    @SerializedName("size_threshold")
    public final int LJIIIZ;

    @SerializedName("size_interval")
    public final long LJIIJ;

    @SerializedName("size_delay")
    public final long LJIIJJI;

    @SerializedName("act_list")
    public final List<String> LJIIL;

    @SerializedName("white_lynx_list")
    public final List<String> LJIILIIL;

    @SerializedName("black_lynx_list")
    public final List<String> LJIILJJIL;

    @SerializedName("black_list")
    public final List<String> LJIILL;

    @SerializedName("white_list")
    public final List<String> LJIILLIIL;

    public final List<String> LIZ() {
        return this.LJIIL;
    }

    public final List<String> LIZIZ() {
        return this.LJIILL;
    }

    public final List<String> LIZJ() {
        return this.LJIILJJIL;
    }

    public final long LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LJI;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final long LJIIIZ() {
        return this.LJIIJ;
    }

    public final List<String> LJIIJ() {
        return this.LJIILLIIL;
    }

    public final List<String> LJIIJJI() {
        return this.LJIILIIL;
    }

    public final Boolean LJIIL() {
        return this.LJII;
    }

    public final Boolean LJIILIIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIILJJIL() {
        return this.LJ;
    }

    public final Boolean LJIILL() {
        return this.LIZLLL;
    }

    public final Boolean LJIILLIIL() {
        return this.LIZJ;
    }

    public C2272511DqQ() {
        this(-1L, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, 30, 30000L, Boolean.FALSE, 100, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 20000L, -1L, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LivePlayActivity", "DetailActivity", "LiveBroadcastActivity"}), null, null, null, null);
    }

    public C2272511DqQ(long j, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, long j2, Boolean bool5, int i2, int i3, long j3, long j4, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        this.LIZ = j;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = i;
        this.LJI = j2;
        this.LJII = bool5;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = j3;
        this.LJIIJJI = j4;
        this.LJIIL = list;
        this.LJIILIIL = list2;
        this.LJIILJJIL = list3;
        this.LJIILL = list4;
        this.LJIILLIIL = list5;
    }
}
