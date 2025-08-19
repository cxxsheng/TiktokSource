package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0pyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536190pyA {

    @SerializedName("enable_worker")
    public boolean LIZ;

    @SerializedName("enable_default_init")
    public boolean LJ;

    @SerializedName("enable_card_init")
    public boolean LJFF;

    @SerializedName("enable_page_init")
    public boolean LJI;

    @SerializedName("enable_na_event_report")
    public boolean LJII;

    @SerializedName("is_only_local")
    public boolean LJIIIZ;

    @SerializedName("res_url")
    public String LJIIJ;

    @SerializedName("page_list")
    public List<String> LJIIJJI;

    @SerializedName("anniex_worker_config")
    public Object LJIIL;

    @SerializedName("subscribe_advance")
    public Integer LJIILIIL;

    @SerializedName("dealy_seconds")
    public int LIZIZ = 10;

    @SerializedName("page_init_delay_seconds")
    public int LIZJ = 10;

    @SerializedName("card_init_delay_seconds")
    public int LIZLLL = 10;

    @SerializedName("enable_page_event_report")
    public boolean LJIIIIZZ = true;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJ() {
        return this.LJIIIZ;
    }
}
