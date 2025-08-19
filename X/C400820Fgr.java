package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400820Fgr {

    @SerializedName("image")
    public boolean LIZ;

    @SerializedName("music")
    public boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C400820Fgr) {
            return CheckNpe.checkEqual(((C400820Fgr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchToHttps:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C400820Fgr() {
        this(false, false);
    }

    public C400820Fgr(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
