package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0g5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156270g5O {

    @SerializedName("offline_prefix")
    public List<String> LIZLLL;

    @SerializedName("access_key")
    public String LIZ = "";

    @SerializedName("online_access_key")
    public String LIZIZ = "";

    @SerializedName("debug_access_key")
    public String LIZJ = "";

    @SerializedName("enable_gecko")
    public boolean LJ = true;

    @SerializedName("enable_buildin")
    public boolean LJFF = true;

    @SerializedName("enable_gecko_template")
    public boolean LJI = true;

    @SerializedName("enable_buildin_template")
    public boolean LJII = true;

    @SerializedName("default_group")
    public String LJIIIIZZ = "default";

    @SerializedName("priority")
    public int LJIIIZ = -1;

    @SerializedName("use_lucky_business_version")
    public boolean LJIIJ = true;

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final List<String> LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final void LJIIIZ() {
        this.LIZJ = "790726a9aad935da182d7f2de6d4140e";
    }

    public final boolean LIZ() {
        String str;
        String str2 = this.LIZJ;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (str = this.LIZIZ) == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(String str) {
        this.LIZIZ = str;
    }
}
