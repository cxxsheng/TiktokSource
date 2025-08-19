package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ac8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187211Ac8 {
    public final InterfaceC2186311Aag LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2187211Ac8) {
            return CheckNpe.checkEqual(((C2187211Ac8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NaviMessageInfo:%s,%s", LIZ());
    }

    public C2187211Ac8(int i, InterfaceC2186311Aag effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = i;
    }
}
