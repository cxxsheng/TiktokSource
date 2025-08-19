package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758130vk8 {
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758130vk8) {
            return CheckNpe.checkEqual(((C1758130vk8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdRealtimeConfig:%s,%s", LIZ());
    }

    public C1758130vk8(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
