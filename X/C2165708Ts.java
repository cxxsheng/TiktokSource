package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.08Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2165708Ts {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("style")
    public final int LIZIZ;

    @SerializedName("close_timeout")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2165708Ts) {
            return CheckNpe.checkEqual(((C2165708Ts) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DesktopFloatIconExp$Config:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C2165708Ts() {
        this(false, 0, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public C2165708Ts(boolean z, int i, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
