package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.14xB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20473814xB {

    @SerializedName("timer_task_key")
    public final String LIZ;

    @SerializedName("expire_state")
    public boolean LIZIZ;

    @SerializedName("timer_config")
    public final C1139700fef LIZJ;

    @SerializedName("pendant_config")
    public final C20489114ze LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20473814xB) {
            return CheckNpe.checkEqual(((C20473814xB) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTimerData:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C20489114ze LIZLLL() {
        return this.LIZLLL;
    }

    public final C1139700fef LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final void LJI(boolean z) {
        this.LIZIZ = z;
    }

    public C20473814xB(String str, boolean z, C1139700fef c1139700fef, C20489114ze c20489114ze, String str2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = c1139700fef;
        this.LIZLLL = c20489114ze;
        this.LJ = str2;
    }
}
