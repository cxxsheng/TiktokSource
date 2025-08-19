package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.11R9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11R9 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("debug_mode")
    public boolean LJ;

    @SerializedName("force_transform")
    public boolean LJFF;

    @SerializedName("switch_zhao_xi_game")
    public boolean LIZIZ = true;

    @SerializedName("switch_from_source")
    public boolean LIZJ = true;

    @SerializedName("switch_enter_from")
    public boolean LIZLLL = true;

    @SerializedName("game_center_data_switch")
    public boolean LJI = true;

    @SerializedName("zhao_xi_game_ids")
    public List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cgmocn000000001000004355", "cgmocn000000000014170286", "cgmocn000000001000006297", "cgmocn000000000014137295", "cgmocn000000001000008259", "cgm-f3be5eb3e726d5ca", "cgm-f7e0392754fc9fd5", "cg43503459d29d0611", "cgm-955ecde5be6ba2fa", "cg419d0618d84a1b07", "cgmocn000000001000006467", "cgmocn000000000015336281", "cgm-01b9f28101174399", "cgmocn000000000003003369"});

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final List<String> LJII() {
        return this.LJII;
    }
}
