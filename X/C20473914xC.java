package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.14xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20473914xC {

    @SerializedName("counter_unique_key")
    public final String LIZ;

    @SerializedName("expire_state")
    public boolean LIZIZ;

    @SerializedName("expire_at")
    public final long LIZJ;

    @SerializedName("target_count")
    public final int LIZLLL;

    @SerializedName("acked_count")
    public int LJ;

    @SerializedName("reach_target")
    public final boolean LJFF;

    @SerializedName("count_action_type")
    public final String LJI;

    @SerializedName("count_timer_config")
    public final C1234470i7W LJII;

    @SerializedName("count_pendant_config")
    public final C20489014zd LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIIZ;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20473914xC) {
            return CheckNpe.checkEqual(((C20473914xC) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyCounterData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final C1234470i7W LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final C20489014zd LJII() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final void LJIIJ(int i) {
        this.LJ = i;
    }

    public final void LJIIJJI(boolean z) {
        this.LIZIZ = z;
    }

    public C20473914xC(String str, boolean z, long j, int i, int i2, boolean z2, String str2, C1234470i7W c1234470i7W, C20489014zd c20489014zd, String str3) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = z2;
        this.LJI = str2;
        this.LJII = c1234470i7W;
        this.LJIIIIZZ = c20489014zd;
        this.LJIIIZ = str3;
    }
}
