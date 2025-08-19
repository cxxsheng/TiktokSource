package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988016xv {

    @SerializedName("channel_id")
    public long LIZ;

    @SerializedName("permit_status")
    public long LIZIZ;

    @SerializedName("room_id")
    public long LIZJ;

    @SerializedName("apply_user_id")
    public long LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public long LJFF;

    @SerializedName("sec_apply_user_id")
    public String LJ = "";

    @SerializedName("sign_extra")
    public String LJI = "";

    @SerializedName("apply_open_id")
    public String LJII = "";

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LIZ() {
        return String.valueOf(this.LIZLLL);
    }

    public final void LJI(long j) {
        this.LIZLLL = j;
    }

    public final void LJII(long j) {
        this.LIZ = j;
    }

    public final void LJIIIIZZ(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIIZ(long j) {
        this.LIZJ = j;
    }

    public final void LJIIJ(long j) {
        this.LJFF = j;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
