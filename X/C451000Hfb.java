package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0Hfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451000Hfb {

    @SerializedName("model_score")
    public final float LIZ;

    @SerializedName("threshold")
    public final float LIZIZ;

    @SerializedName("show_type")
    public final String LIZJ;

    @SerializedName("frequency_control")
    public final int LIZLLL;

    @SerializedName("form_data")
    public final JSONObject LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C451000Hfb) {
            return CheckNpe.checkEqual(((C451000Hfb) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionBootResponseData:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final JSONObject LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LIZIZ;
    }

    public C451000Hfb(float f, float f2, String str, int i, JSONObject jSONObject) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = jSONObject;
    }
}
