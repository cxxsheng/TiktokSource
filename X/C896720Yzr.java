package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Yzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896720Yzr {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C896720Yzr) {
            return CheckNpe.checkEqual(((C896720Yzr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiSseDataHandleModuleConfig:%s", LIZ());
    }

    public C896720Yzr() {
        this(false);
    }

    public C896720Yzr(boolean z) {
        this.LIZ = z;
    }
}
