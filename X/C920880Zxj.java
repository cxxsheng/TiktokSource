package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920880Zxj {

    @SerializedName("use_less_freq")
    public boolean LIZJ;

    @SerializedName("show_pages")
    public List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_tablive"});

    @SerializedName("gap_count")
    public long LIZIZ = 2;

    @SerializedName("show_count_one_day")
    public int LIZLLL = 1;

    @SerializedName("not_click_count")
    public long LJ = 2;

    @SerializedName("dont_show_days")
    public long LJFF = 7;

    @SerializedName("continue_dont_show_days")
    public long LJI = 30;

    @SerializedName("always_dont_show_days")
    public long LJII = 30;

    @SerializedName("show_count_one_day_less_freq")
    public int LJIIIIZZ = 2;

    @SerializedName("not_click_count_less_freq")
    public long LJIIIZ = 3;

    @SerializedName("dont_show_days_less_freq")
    public long LJIIJ = 7;

    @SerializedName("continue_dont_show_days_less_freq")
    public long LJIIJJI = 15;

    @SerializedName("always_dont_show_days_less_freq")
    public long LJIIL = 30;

    public final long LIZ() {
        return this.LJI;
    }

    public final long LIZIZ() {
        return this.LJIIJJI;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LJIIJ;
    }

    public final long LJ() {
        return this.LJII;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final long LJII() {
        return this.LJ;
    }

    public final long LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIJJI() {
        return this.LIZ;
    }

    public final boolean LJIIL() {
        return this.LIZJ;
    }
}
