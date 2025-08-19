package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405640Fod {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405640Fod) {
            return CheckNpe.checkEqual(((C405640Fod) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanQrCodeSuccessEvent:%s", LIZ());
    }

    public C405640Fod(long j) {
        this.LIZ = j;
    }
}
