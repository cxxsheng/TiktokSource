package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ca2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021510ca2 implements InterfaceC1007790cDu {
    public final AbstractC1021500ca1 LIZ;
    public final String LIZIZ;
    public final List<C1021060cZJ> LIZJ;
    public final String LIZLLL;
    public final Object LJ;
    public boolean LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1021510ca2) {
            return CheckNpe.checkEqual(((C1021510ca2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachUpdateData:%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC1007790cDu
    public final Object LIZ() {
        return this.LJ;
    }

    public C1021510ca2(AbstractC1021500ca1 trigger, String tabId, List<C1021060cZJ> entities, String requestId, Object mrContextRef) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(entities, "entities");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        this.LIZ = trigger;
        this.LIZIZ = tabId;
        this.LIZJ = entities;
        this.LIZLLL = requestId;
        this.LJ = mrContextRef;
    }
}
