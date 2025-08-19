package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1033403uD {

    @SerializedName("data")
    public final C1034803uR LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1102720eh1 LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033403uD) {
            return CheckNpe.checkEqual(((C1033403uD) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoinTaskResponse:%s,%s,%s", LIZJ());
    }

    public final C1034803uR LIZ() {
        return this.LIZ;
    }

    public final C1102720eh1 LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        if (this.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public C1033403uD() {
        this(new C1034803uR(0, 0L, "", 0, null, null, Boolean.FALSE, null, null, null, null, null), new C1102720eh1(null, false), 0);
    }

    public C1033403uD(C1034803uR data, C1102720eh1 extra, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = data;
        this.LIZIZ = extra;
        this.LIZJ = i;
    }
}
