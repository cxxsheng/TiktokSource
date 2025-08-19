package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iV9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249120iV9 {

    @SerializedName("api_id")
    public int LIZ;

    @SerializedName("event_id")
    public String LIZIZ;

    @SerializedName("call_time")
    public long LIZJ;

    @SerializedName("cert_token")
    public String LIZLLL;

    @SerializedName("page")
    public String LJ;

    @SerializedName("fe_page")
    public String LJFF;

    @SerializedName("stack")
    public String LJI;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJII;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249120iV9) {
            return CheckNpe.checkEqual(((C1249120iV9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReasonablePermissionManager$ApiCallEntry:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1249120iV9() {
        this(-1, "", Long.MAX_VALUE, "", "", "", "", "");
    }

    public C1249120iV9(int i, String str, long j, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
