package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CY6, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CY6 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("enable_user_settings")
    public final int LIZIZ;

    @SerializedName("default_setting")
    public final int LIZJ;

    @SerializedName("enable_album")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CY6) {
            return CheckNpe.checkEqual(((C1CY6) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BgAudioPlaybackModeConfigBean:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1CY6() {
        this(0, 0, 0, 0);
    }

    public C1CY6(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
