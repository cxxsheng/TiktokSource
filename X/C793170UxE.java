package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793170UxE {

    @SerializedName("ignore_ec_store_component")
    public boolean LIZ;

    @SerializedName("ignore_friend_component")
    public boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C793170UxE) {
            return CheckNpe.checkEqual(((C793170UxE) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoftAdIgnoreConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C793170UxE() {
        this(false, false);
    }

    public C793170UxE(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
