package X;

import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ZPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903470ZPq {

    @SerializedName("degrade_mode")
    public int LIZ;

    @SerializedName("allow_share_scene")
    public final List<String> LIZIZ;

    @SerializedName("legal_displays")
    public final List<Integer> LIZJ;

    @SerializedName("surface_enable")
    public final boolean LIZLLL;

    @SerializedName("decimal_opt")
    public final boolean LJ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<Integer> LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C903470ZPq() {
        LivePlayerScene.LIZ.getClass();
        this.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(LivePlayerScene.LJIIIZ.LIZJ, LivePlayerScene.LJIJJ.LIZJ);
        this.LIZJ = CollectionsKt__CollectionsKt.arrayListOf(2101, 2201);
        this.LIZLLL = true;
        this.LJ = true;
    }
}
