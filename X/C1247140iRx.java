package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247140iRx {

    @SerializedName("warning_type")
    public final String LIZ;

    @SerializedName("effect_expression")
    public final String LIZIZ;

    @SerializedName("condition_expression")
    public final String LIZJ;

    @SerializedName("extra_info")
    public final Map<String, String> LIZLLL;

    @SerializedName("upload_alog")
    public final Boolean LJ;

    @SerializedName("filter_event_extra_info")
    public final Boolean LJFF;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247140iRx) {
            return CheckNpe.checkEqual(((C1247140iRx) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ControlConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C1247140iRx() {
        this(null, "true", "true", null, null, null);
    }

    public C1247140iRx(String str, String str2, String str3, Map<String, String> map, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
        this.LJ = bool;
        this.LJFF = bool2;
    }
}
