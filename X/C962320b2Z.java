package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962320b2Z {

    @SerializedName("enable_go_into_fullpage")
    public boolean LIZ;

    @SerializedName("enable_auto_slides_auto_replay")
    public boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962320b2Z) {
            return CheckNpe.checkEqual(((C962320b2Z) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdImageUnityConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C962320b2Z() {
        this(false, false);
    }

    public C962320b2Z(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
