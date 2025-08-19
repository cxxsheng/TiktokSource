package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238200iDX {

    @SerializedName("live_opt_config")
    public int LIZ;

    @SerializedName("scene_recommend_delay")
    public long LIZIZ;

    @SerializedName("live_preview_init_concurrent_config")
    public int LIZJ;

    @SerializedName("live_avatar_init_concurrent_config")
    public int LIZLLL;

    @SerializedName("live_scenes_init_config")
    public C777420UUv LJ = new C777420UUv(MapsKt__MapsKt.emptyMap());

    @SerializedName("live_active_strategy_config")
    public C1238210iDY LJFF;

    @SerializedName("live_initialize_opt_setting")
    public JsonObject LJI;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final C1238210iDY LIZIZ() {
        return this.LJFF;
    }

    public final JsonObject LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final C777420UUv LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final void LJIIIZ() {
        this.LIZ = 151;
    }

    public final void LJII(C1238210iDY c1238210iDY) {
        this.LJFF = c1238210iDY;
    }

    public final void LJIIIIZZ(JsonObject jsonObject) {
        this.LJI = jsonObject;
    }

    public final void LJIIJ(C777420UUv c777420UUv) {
        Intrinsics.checkNotNullParameter(c777420UUv, "<set-?>");
        this.LJ = c777420UUv;
    }
}
