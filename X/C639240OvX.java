package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639240OvX {

    @SerializedName("enable_miniapp")
    public final boolean LIZ;

    @SerializedName("enable_develop_miniapp")
    public final boolean LIZIZ;

    @SerializedName("livecore_outfps")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C639240OvX) {
            return CheckNpe.checkEqual(((C639240OvX) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveInteractiveToolsMiniAppConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C639240OvX() {
        this(false, false, 20);
    }

    public C639240OvX(boolean z, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
    }
}
