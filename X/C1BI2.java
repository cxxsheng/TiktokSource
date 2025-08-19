package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BI2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BI2 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("support_scenes")
    public final List<String> LIZIZ;

    @SerializedName("support_aweme_types")
    public final List<Integer> LIZJ;

    @SerializedName("setting_icon_scenes")
    public final List<String> LIZLLL;

    @SerializedName("is_force_mute")
    public final boolean LJ;

    @SerializedName("is_force_pause")
    public final boolean LJFF;

    @SerializedName("enable_window_collapse")
    public final boolean LJI;

    @SerializedName("enable_drag_window_collapse")
    public final boolean LJII;

    @SerializedName("enable_play_completed_collapse")
    public final boolean LJIIIIZZ;

    @SerializedName("play_completed_collapse_delay_ms")
    public final long LJIIIZ;

    @SerializedName("enable_click_inner_collapse")
    public final boolean LJIIJ;

    @SerializedName("enable_scroll_list_collapse")
    public final boolean LJIIJJI;

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        return this.LJIIJJI;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public final long LJI() {
        return this.LJIIIZ;
    }

    public final List<String> LJII() {
        return this.LIZLLL;
    }

    public final List<Integer> LJIIIIZZ() {
        return this.LIZJ;
    }

    public final List<String> LJIIIZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIJ() {
        return this.LJ;
    }

    public final boolean LJIIJJI() {
        return this.LJFF;
    }

    public C1BI2() {
        this(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.arrayListOf(0, 4, 68), CollectionsKt__CollectionsKt.arrayListOf("click_bottom_homepage_tab"), false, false, false, true, true, PageSessionHandleDelay.DEFAULT, true, true);
    }

    public C1BI2(int i, List<String> supportScenes, List<Integer> supportAwemeTypes, List<String> settingIconScenes, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(supportScenes, "supportScenes");
        Intrinsics.checkNotNullParameter(supportAwemeTypes, "supportAwemeTypes");
        Intrinsics.checkNotNullParameter(settingIconScenes, "settingIconScenes");
        this.LIZ = i;
        this.LIZIZ = supportScenes;
        this.LIZJ = supportAwemeTypes;
        this.LIZLLL = settingIconScenes;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = j;
        this.LJIIJ = z6;
        this.LJIIJJI = z7;
    }
}
