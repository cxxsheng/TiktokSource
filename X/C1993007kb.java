package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1993007kb {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("placeHolderScale")
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1993007kb) {
            return CheckNpe.checkEqual(((C1993007kb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMChatThemeBgJumpExp$Config:%s,%s", LIZ());
    }

    public final double LIZIZ() {
        return this.LIZIZ;
    }

    public C1993007kb() {
        this(false, 0.125d);
    }

    public C1993007kb(boolean z, double d) {
        this.LIZ = z;
        this.LIZIZ = d;
    }
}
