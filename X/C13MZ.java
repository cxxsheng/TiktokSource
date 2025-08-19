package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MZ {
    public final String LIZ;
    public final List<SimBitRate> LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C13MZ() {
        throw null;
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13MZ) {
            return CheckNpe.checkEqual(((C13MZ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnhanceResult:%s,%s,%s,%s", LIZIZ());
    }

    public final void LIZ(int i, int i2) {
        if (i != 1) {
            if (i == 2) {
                this.LIZLLL = i2;
                return;
            }
            return;
        }
        this.LIZJ = i2;
    }

    public C13MZ(String sourceId, List brList) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(brList, "brList");
        this.LIZ = sourceId;
        this.LIZIZ = brList;
        this.LIZJ = 100;
        this.LIZLLL = 100;
    }
}
