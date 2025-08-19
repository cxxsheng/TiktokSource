package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236471CYo {
    public final long LIZ;
    public final boolean LIZIZ;
    public final InterfaceC2236481CYp LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2236471CYo) {
            return CheckNpe.checkEqual(((C2236471CYo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LottieAnimationEvent:%s,%s,%s", LIZ());
    }

    public C2236471CYo(long j, boolean z, C2240021Cf7 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = callback;
    }
}
