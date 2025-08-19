package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987716xs {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("to_room_id")
    public long LIZIZ;

    @SerializedName("to_user_id")
    public long LIZJ;

    @SerializedName("apply_type")
    public long LJ;

    @SerializedName("channel_id")
    public long LJI;

    @SerializedName("sec_to_user_id")
    public String LIZLLL = "";

    @SerializedName(Scene.SCENE_SERVICE)
    public long LJFF = 7;

    @SerializedName("client_attached_info")
    public String LJII = "";

    @SerializedName("to_open_id")
    public String LJIIIIZZ = "";

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final String LJIILL() {
        return String.valueOf(this.LIZJ);
    }

    public final void LJII(long j) {
        this.LJ = j;
    }

    public final void LJIIIIZZ(long j) {
        this.LJI = j;
    }

    public final void LJIIJ(long j) {
        this.LIZ = j;
    }

    public final void LJIIJJI(long j) {
        this.LJFF = j;
    }

    public final void LJIILIIL(long j) {
        this.LIZIZ = j;
    }

    public final void LJIILJJIL(long j) {
        this.LIZJ = j;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }
}
