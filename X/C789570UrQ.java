package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789570UrQ {
    public final String LIZ = "page_switch";
    public final int LIZIZ = 1;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C789570UrQ) {
            return CheckNpe.checkEqual(((C789570UrQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdleSignalCenter$Signal:%s,%s,%s", LIZ());
    }

    public C789570UrQ(long j) {
        this.LIZJ = j;
    }
}
