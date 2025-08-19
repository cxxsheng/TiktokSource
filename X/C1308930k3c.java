package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0k3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308930k3c {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("default_enable_state")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1308930k3c) {
            return CheckNpe.checkEqual(((C1308930k3c) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenEnableAutoPlayConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1308930k3c() {
        this(false, false);
    }

    public C1308930k3c(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
