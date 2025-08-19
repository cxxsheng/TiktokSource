package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Anz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277840Anz {

    @SerializedName("adapt_multi_tab")
    public final boolean LJ;

    @SerializedName("use_new_config")
    public final boolean LJFF;

    @SerializedName("livetab_use_new_config")
    public final boolean LJIIIIZZ;

    @SerializedName("refactor_empty")
    public final boolean LJIIIZ;

    @SerializedName("style_type")
    public final int LIZ = -1;

    @SerializedName("show_mill_ms")
    public final int LIZIZ = 10000;

    @SerializedName("follow_entrances")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("jump_factor")
    public final float LIZLLL = 0.24f;

    @SerializedName("entrance_item_config")
    public final Map<String, C1414905Yy> LJI = MapsKt__MapsKt.emptyMap();

    @SerializedName("feedback_bug_fix")
    public final boolean LJII = true;

    @SerializedName("enter_source_fix")
    public final boolean LJIIJ = true;

    public final boolean LIZ() {
        return this.LJIIJ;
    }

    public final Map<String, C1414905Yy> LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }
}
