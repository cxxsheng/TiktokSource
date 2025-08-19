package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909620ZfZ<STATE, EVENT, SIDE_EFFECT> extends AbstractC909630Zfa<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C909620ZfZ) {
            return CheckNpe.checkEqual(((C909620ZfZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateMachine$Transition$Invalid:%s,%s", LIZJ());
    }

    @Override // X.AbstractC909630Zfa
    public final EVENT LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC909630Zfa
    public final STATE LIZIZ() {
        return this.LIZ;
    }

    public C909620ZfZ(STATE fromState, EVENT event) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = fromState;
        this.LIZIZ = event;
    }
}
