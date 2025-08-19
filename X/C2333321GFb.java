package X;

import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333321GFb {

    @SerializedName("is_enable_msg_reach")
    public final boolean LIZ;

    @SerializedName("is_enable_global")
    public final boolean LIZIZ;

    @SerializedName("is_enable_top_tab")
    public final boolean LIZJ;

    @SerializedName("is_enable_bottom_tab")
    public final boolean LIZLLL;

    @SerializedName("enable_tab_ids")
    public final Set<String> LJ;

    @SerializedName("enable_component_ids")
    public final Set<String> LJFF;

    @SerializedName("enable_red_point")
    public final boolean LJI;

    @SerializedName("enable_badge_text")
    public final boolean LJII;

    @SerializedName("enable_badge_count")
    public final boolean LJIIIIZZ;

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final Set<String> LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final Set<String> LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public C2333321GFb() {
        this(false, false, false, false, SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), false, false, false);
    }

    public C2333321GFb(boolean z, boolean z2, boolean z3, boolean z4, Set<String> enableTabIds, Set<String> enableComponentIds, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(enableTabIds, "enableTabIds");
        Intrinsics.checkNotNullParameter(enableComponentIds, "enableComponentIds");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = enableTabIds;
        this.LJFF = enableComponentIds;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
    }
}
