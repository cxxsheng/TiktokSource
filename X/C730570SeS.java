package X;

import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730570SeS {
    public final InterfaceC741680SwN LIZ;
    public final InfiniPackMode LIZIZ;
    public final InfiniPackMode LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C730570SeS) {
            return CheckNpe.checkEqual(((C730570SeS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackModeWrapper:%s,%s,%s", LIZ());
    }

    public C730570SeS(InterfaceC741680SwN pack, InfiniPackMode oldMode, InfiniPackMode newMode) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(oldMode, "oldMode");
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        this.LIZ = pack;
        this.LIZIZ = oldMode;
        this.LIZJ = newMode;
    }
}
