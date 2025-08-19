package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISQ {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ISQ) {
            return CheckNpe.checkEqual(((C0ISQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTagOpt2Settings$SearchTagOpt2SettingsBean:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C0ISQ() {
        this(true);
    }

    public C0ISQ(boolean z) {
        this.LIZ = z;
    }
}
