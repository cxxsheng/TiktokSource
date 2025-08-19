package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ejo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104450ejo {

    @SerializedName("teen_mode")
    public boolean LIZ;

    @SerializedName("basic_mode")
    public boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1104450ejo) {
            return CheckNpe.checkEqual(((C1104450ejo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HostInfo:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1104450ejo() {
        this(false, false);
    }

    public C1104450ejo(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
