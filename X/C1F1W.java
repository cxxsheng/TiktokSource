package X;

import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1F1W, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F1W {
    public C0E66 LIZ;
    public final String LIZIZ;
    public C363060E5d LIZJ;
    public PipDataNode LIZLLL;
    public final C2301791EwY LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1F1W) {
            return CheckNpe.checkEqual(((C1F1W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventContextV1:%s,%s,%s,%s", LIZ());
    }

    public C1F1W(String str, C363060E5d c363060E5d, PipDataNode pipDataNode, C2301791EwY c2301791EwY) {
        this.LIZIZ = str;
        this.LIZJ = c363060E5d;
        this.LIZLLL = pipDataNode;
        this.LJ = c2301791EwY;
    }
}
