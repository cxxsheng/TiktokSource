package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1400905To {
    public final List<C752010TVc> LIZ;
    public final int LIZIZ;
    public final InterfaceC741680SwN LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1400905To) {
            return CheckNpe.checkEqual(((C1400905To) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverChangeThumbsStates:%s,%s,%s", LIZ());
    }

    public C1400905To(List<C752010TVc> data, int i, InterfaceC741680SwN curPack) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = curPack;
    }
}
