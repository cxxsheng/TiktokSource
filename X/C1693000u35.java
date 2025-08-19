package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0u35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693000u35 {

    @SerializedName("enable_cross_data")
    public final boolean LIZ;

    @SerializedName("enable_scene")
    public final Map<String, List<String>> LIZIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("advertising_placement_enable")
    public final boolean LIZJ;

    @SerializedName("advertising_placement_enable_for_same_param")
    public final boolean LIZLLL;

    @SerializedName("enable_iaa_standby")
    public final boolean LJ;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final Map<String, List<String>> LJ() {
        return this.LIZIZ;
    }
}
