package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0a3N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924380a3N {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("pk_text")
    public String LIZIZ = "去助力主播";

    @SerializedName("start_interval")
    public long LIZJ = 5;

    @SerializedName("showing_duration")
    public long LIZLLL = 10;

    @SerializedName("show_pages")
    public List<String> LJ = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    @SerializedName("not_click_count")
    public Long LJFF = 4L;

    @SerializedName("dont_show_days")
    public Long LJI = 3L;

    @SerializedName("url")
    public String LJII = "sslocal://webcast_redirect?entry=gift_exhibition_hall_lynx3&url_query=source%3Dlive_cell_giftwall";

    public final Long LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZLLL;
    }

    public final long LJII() {
        return this.LIZJ;
    }
}
