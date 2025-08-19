package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SOA {
    public final boolean LIZ;
    public final UIEvent<Unit> LIZIZ;
    public final UIEvent<Unit> LIZJ;
    public final UIEvent<Boolean> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SOA)) {
            return false;
        }
        C0SOA c0soa = (C0SOA) obj;
        return this.LIZ == c0soa.LIZ && Intrinsics.areEqual(this.LIZIZ, c0soa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0soa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0soa.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        UIEvent<Unit> uIEvent = this.LIZIZ;
        int iHashCode = (i + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Unit> uIEvent2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Boolean> uIEvent3 = this.LIZLLL;
        return iHashCode2 + (uIEvent3 != null ? uIEvent3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsoleState(undoStateChanged=");
        sb.append(this.LIZ);
        sb.append(", toPlay=");
        sb.append(this.LIZIZ);
        sb.append(", toPause=");
        sb.append(this.LIZJ);
        sb.append(", showOrHideRightBtn=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SOA(boolean z, UIEvent<Unit> uIEvent, UIEvent<Unit> uIEvent2, UIEvent<Boolean> uIEvent3) {
        this.LIZ = z;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = uIEvent3;
    }
}
