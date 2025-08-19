package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961420b17 {

    @SerializedName("feed_enable")
    public final boolean LIZ;

    @SerializedName("comment_enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961420b17) {
            return CheckNpe.checkEqual(((C961420b17) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPMultiShareConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C961420b17() {
        this(false, false);
    }

    public C961420b17(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
