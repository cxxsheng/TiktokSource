package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243430iLy {

    @SerializedName("sdk_kit_config")
    public final String LIZ;

    @SerializedName("rule_engine_strategy_sets_v2")
    public final String LIZIZ;

    @SerializedName("sensitive_path_config")
    public final String LIZJ;

    @SerializedName("timon_encryption_list")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243430iLy) {
            return CheckNpe.checkEqual(((C1243430iLy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Settings$Config:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C1243430iLy() {
        this("", "", "", "");
    }

    public C1243430iLy(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }

    public static C1243430iLy LIZ(C1243430iLy c1243430iLy, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = c1243430iLy.LIZ;
        }
        if ((i & 2) != 0) {
            str2 = c1243430iLy.LIZIZ;
        }
        if ((i & 4) != 0) {
            str3 = c1243430iLy.LIZJ;
        }
        if ((i & 8) != 0) {
            str4 = c1243430iLy.LIZLLL;
        }
        c1243430iLy.getClass();
        return new C1243430iLy(str, str2, str3, str4);
    }
}
