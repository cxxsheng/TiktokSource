package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BH {
    public final C10BJ LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10BH) {
            return CheckNpe.checkEqual(((C10BH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelTabRefreshData:%s,%s,%s", LIZ());
    }

    public C10BH(C10BJ data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
        this.LIZJ = i;
    }

    public /* synthetic */ C10BH(C10BJ c10bj, boolean z, int i, int i2) {
        this(c10bj, (i & 2) != 0 ? false : z, (i & 4) != 0 ? -1 : 0);
    }
}
