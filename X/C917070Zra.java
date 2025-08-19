package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0Zra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917070Zra {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("show_pages")
    public List<String> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    @SerializedName("start_time")
    public long LIZJ = 5;

    @SerializedName("show_duration")
    public long LIZLLL = 10;

    @SerializedName("not_click_times")
    public int LJ = 3;

    @SerializedName("dont_show_days")
    public int LJFF = 3;

    @SerializedName("show_content")
    public String LJI = "关注Ta 进房参与互动";

    public final int LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LIZJ;
    }
}
