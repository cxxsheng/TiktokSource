package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569010MDg implements InterfaceC534800KrT {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C569010MDg) {
            return CheckNpe.checkEqual(((C569010MDg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobAnimTimeEvent:%s,%s,%s", LIZ());
    }

    public C569010MDg(String refreshMethod, boolean z) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        this.LIZ = refreshMethod;
        this.LIZIZ = z;
        this.LIZJ = true;
    }
}
