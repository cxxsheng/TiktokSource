package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20962116tk {

    @SerializedName("channel_id")
    public long LIZ;

    @SerializedName("to_room_id")
    public long LIZIZ;

    @SerializedName("to_user_id")
    public long LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public long LJ;

    @SerializedName("cancel_type")
    public int LJFF;

    @SerializedName("sec_to_user_id")
    public String LIZLLL = "";

    @SerializedName("request_source")
    public String LJI = "";

    @SerializedName("sign_extra")
    public String LJII = "";

    @SerializedName("to_open_id")
    public String LJIIIIZZ = "";

    public final int LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public final String LJIILIIL() {
        return String.valueOf(this.LIZJ);
    }

    public final void LJI(int i) {
        this.LJFF = i;
    }

    public final void LJII(long j) {
        this.LIZ = j;
    }

    public final void LJIIIZ(long j) {
        this.LJ = j;
    }

    public final void LJIIJJI(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIL(long j) {
        this.LIZJ = j;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }
}
