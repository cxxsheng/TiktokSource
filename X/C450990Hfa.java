package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450990Hfa {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("scene_category")
    public final String LIZIZ;

    @SerializedName("request_id")
    public final String LIZJ;

    @SerializedName("time_stamp")
    public final long LIZLLL;

    @SerializedName("strategy_version")
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C450990Hfa) {
            return CheckNpe.checkEqual(((C450990Hfa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LeaveAppHistory:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public C450990Hfa(String str, String str2, String str3, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = i;
    }
}
