package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.state.StateMachine;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909910Zg2<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final Map<StateMachine.Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
    public final List<Function1<AbstractC909960Zg7<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C909910Zg2) {
            return CheckNpe.checkEqual(((C909910Zg2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateMachine$Graph:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C909910Zg2(STATE initialState, Map<StateMachine.Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> stateDefinitions, List<? extends Function1<? super AbstractC909960Zg7<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> onTransitionListeners) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(stateDefinitions, "stateDefinitions");
        Intrinsics.checkNotNullParameter(onTransitionListeners, "onTransitionListeners");
        this.LIZ = initialState;
        this.LIZIZ = stateDefinitions;
        this.LIZJ = onTransitionListeners;
    }
}
