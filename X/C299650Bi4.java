package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bi4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299650Bi4 {
    public final InterfaceC299680Bi7 LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C299650Bi4) {
            return CheckNpe.checkEqual(((C299650Bi4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Listener:%s,%s", LIZ());
    }

    public C299650Bi4(C299350Bha listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = z;
    }
}
