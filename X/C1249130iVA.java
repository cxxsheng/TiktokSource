package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249130iVA {

    @SerializedName("permission_name")
    public final String LIZ;

    @SerializedName("event_id")
    public String LIZIZ;

    @SerializedName("grant_time")
    public final long LIZJ;

    @SerializedName("cert_token")
    public final String LIZLLL;

    @SerializedName("page")
    public final String LJ;

    @SerializedName("fe_page")
    public final String LJFF;

    @SerializedName("stack")
    public final String LJI;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249130iVA) {
            return CheckNpe.checkEqual(((C1249130iVA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReasonablePermissionManager$GrantPermissionEntry:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1249130iVA() {
        this("", "", Long.MAX_VALUE, "", "", "", "", "");
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public C1249130iVA(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
    }
}
