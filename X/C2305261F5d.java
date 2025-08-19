package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.1F5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305261F5d {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("loop_index")
    public int LJIIIIZZ;

    @SerializedName("error_code")
    public int LJIIJ;

    @SerializedName("origin_schema")
    public String LIZIZ = "";

    @SerializedName("resolved_schema")
    public String LIZJ = "";

    @SerializedName("config_type")
    public String LIZLLL = "";

    @SerializedName("config_version")
    public String LJ = "";

    @SerializedName("sdk_version")
    public String LJFF = "";

    @SerializedName("entry")
    public String LJI = "";

    @SerializedName("default_schema")
    public String LJII = "";

    @SerializedName("rule_types")
    public JSONArray LJIIIZ = new JSONArray();

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public String LJIIJJI = "";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final JSONArray LIZJ() {
        return this.LJIIIZ;
    }

    public final void LJIIL() {
        this.LJFF = "9.2.0";
    }

    public final void LJII(int i) {
        this.LJIIJ = i;
    }

    public final void LJIIIZ(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJIILIIL(int i) {
        this.LIZ = i;
    }

    public final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public C2305261F5d(C2305271F5e c2305271F5e) {
    }
}
