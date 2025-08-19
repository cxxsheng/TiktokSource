package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.150F, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150F {

    @SerializedName("task_reward_result")
    public final C801402xt LIZ;

    @SerializedName("token")
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("diversion_info")
    public final C14JL LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C150F) {
            return CheckNpe.checkEqual(((C150F) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$PageView:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final C14JL LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final C801402xt LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C150F(C801402xt c801402xt, String str, String str2, C14JL c14jl, String str3) {
        this.LIZ = c801402xt;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c14jl;
        this.LJ = str3;
    }
}
