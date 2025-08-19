package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865640yXX {

    @SerializedName("bar_enable")
    public final boolean LIZ;

    @SerializedName("close_exit_days")
    public final int LIZIZ;

    @SerializedName("exit_days")
    public final int LIZJ;

    @SerializedName("chat_setting_page")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865640yXX) {
            return CheckNpe.checkEqual(((C1865640yXX) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMMessageTopPushGuideOptConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1865640yXX() {
        this(false, 3, 7, false);
    }

    public C1865640yXX(boolean z, int i, int i2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
    }
}
