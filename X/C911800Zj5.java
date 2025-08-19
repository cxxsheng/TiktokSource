package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0Zj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911800Zj5 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("first_predict_delay_ms")
    public final long LIZIZ;

    @SerializedName("max_predict_count")
    public final int LIZLLL;

    @SerializedName("timer_predict_enable")
    public final boolean LJ;

    @SerializedName("ab_params")
    public Map<String, ? extends Object> LJI;

    @SerializedName("show_toast_enable")
    public boolean LJII;

    @SerializedName("max_allowed_predict_room_count")
    public final List<Integer> LIZJ = CollectionsKt__CollectionsJVMKt.listOf(0);

    @SerializedName("timer_predict_duration")
    public final long LJFF = 5000;

    @SerializedName("predict_type")
    public String LJIIIIZZ = "inner_first_room_slide";

    public final Map<String, Object> LIZ() {
        return this.LJI;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public final boolean LJII() {
        return this.LJ;
    }
}
