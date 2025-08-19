package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1468405iB {
    public final InterfaceC1468505iC LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1468405iB) {
            return CheckNpe.checkEqual(((C1468405iB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CountDownListenerStore:%s,%s", LIZ());
    }

    public C1468405iB(long j, InterfaceC1468505iC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = j;
    }
}
