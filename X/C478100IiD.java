package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478100IiD {
    public final Object LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C478100IiD) {
            return CheckNpe.checkEqual(((C478100IiD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LockConfig:%s,%s", LIZ());
    }

    public C478100IiD(Object lock, int i) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.LIZ = lock;
        this.LIZIZ = i;
    }
}
