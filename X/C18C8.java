package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18C8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C8 {

    @SerializedName("enable_setting_entrance")
    public final int LIZ;

    @SerializedName("enable_invite")
    public final int LIZIZ;

    @SerializedName("enable_share")
    public final int LIZJ;

    @SerializedName("enable_enter_chat")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18C8) {
            return CheckNpe.checkEqual(((C18C8) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMAIDoubleInviteConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C18C8() {
        this(1, 1, 1, 1);
    }

    public C18C8(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
