package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Kip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529440Kip {

    @SerializedName("gen_max_polling_count")
    public int LIZ = 30;

    @SerializedName("gen_error_polling_count")
    public int LIZIZ = 3;

    @SerializedName("gen_polling_interval")
    public long LIZJ = 5;

    @SerializedName("gen_time_gap")
    public long LIZLLL = 600;

    @SerializedName("aggr_basic_info_gap")
    public long LJ = 600;

    @SerializedName("del_record_request_gap")
    public long LJFF = 600;

    @SerializedName("msg_ext_trigger_valid_gap")
    public int LJI = 10;

    @SerializedName("msg_response_time_gap")
    public int LJII = 30;

    @SerializedName("max_seq_num")
    public int LJIIIIZZ = 10;

    @SerializedName("sync_track_enable")
    public int LJIIIZ = 1;

    @SerializedName("sync_memory_enable")
    public int LJIIJ = 1;

    @SerializedName("gen_memory_enable")
    public int LJIIJJI = 1;

    @SerializedName("input_status_enable")
    public int LJIIL = 1;

    @SerializedName("input_status_content")
    public String LJIILIIL = "精灵正在输入中...";

    @SerializedName("input_interval")
    public long LJIILJJIL = 25;

    @SerializedName("sync_ask_config")
    public HashMap<String, Long> LJIILL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("msg_ext", 30L), TuplesKt.to("user_online", 600L), TuplesKt.to("enter_chat", 600L), TuplesKt.to("elf_settings", 1L));

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final long LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJIILIIL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIL;
    }

    public final long LJIIIZ() {
        return this.LJIILJJIL;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final HashMap<String, Long> LJIILIIL() {
        return this.LJIILL;
    }

    public final int LJIILJJIL() {
        return this.LJIIJ;
    }

    public final int LJIILL() {
        return this.LJIIIZ;
    }

    public final long LJIIJJI() {
        return this.LJI * 1000;
    }

    public final long LJIIL() {
        return this.LJII * 1000;
    }
}
