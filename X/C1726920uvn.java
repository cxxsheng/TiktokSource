package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726920uvn {

    @SerializedName("conv_id")
    public String LIZ;

    @SerializedName("is_send_role_notice")
    public boolean LIZIZ;

    @SerializedName("is_send_finish_notice")
    public boolean LIZJ;

    @SerializedName("is_report_finish_status")
    public boolean LIZLLL;

    @SerializedName("is_say_hello")
    public boolean LJ;

    @SerializedName("task_id")
    public String LJFF = "";

    @SerializedName("task_token")
    public String LJI = "";

    @SerializedName("enter_from")
    public String LJII = "";

    @SerializedName("schema_list")
    public List<String> LJIIIIZZ;

    public final void LJIIIZ() {
        this.LIZLLL = true;
    }

    public final void LJIIJ() {
        this.LJ = true;
    }

    public final void LJIIL() {
        this.LIZJ = true;
    }

    public final void LJIILIIL() {
        this.LIZIZ = true;
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final List<String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final void LJIIIIZZ(String str) {
        this.LJII = str;
    }

    public final void LJIIJJI(List<String> list) {
        this.LJIIIIZZ = list;
    }

    public final void LJIILJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public final void LJIILL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }
}
