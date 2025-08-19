package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS752S0100000_43;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17BR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BR {
    public final Function1<AbstractC909630Zfa<? extends C17D6, ? extends AbstractC21029917Be, ? extends C17DC>, Unit> LIZ;
    public final C17BK LIZIZ;
    public final StateMachine<C17D6, AbstractC21029917Be, C17DC> LIZJ;
    public final C17B1 LIZLLL;

    public static void LIZIZ(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder) {
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C17C5.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 16));
    }

    public static void LIZ(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder) {
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C21035817Dl.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 14));
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C21035717Dk.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 15));
    }

    public static void LIZJ(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder) {
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C21035517Di.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 27));
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C17C6.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 28));
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C17CF.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 29));
        stateDefinitionBuilder.LIZIZ(C659610PnI.LIZ(C21035417Dh.class), new AObjectS752S0100000_43(stateDefinitionBuilder, 30));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.17BJ] */
    public C17BR(C21031517Bu scope, AObjectS332S0100000_43 listener, final C17AJ onlineListCallback) {
        final C17BK c17bk = new C17BK();
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(onlineListCallback, "onlineListCallback");
        this.LIZ = listener;
        this.LIZIZ = c17bk;
        final StateMachine<C17D6, AbstractC21029917Be, C17DC> stateMachineLIZ = C909600ZfX.LIZ(new AObjectS332S0100000_43(this, 83));
        this.LIZJ = stateMachineLIZ;
        final C17B1 c17b1 = new C17B1(scope, new C17CV(stateMachineLIZ, c17bk, onlineListCallback) { // from class: X.17BJ
            public final StateMachine<C17D6, AbstractC21029917Be, C17DC> LIZ;
            public final C17BK LIZIZ;
            public final C17AJ LIZJ;

            @Override // X.C17CV
            public final C17AJ LJFF() {
                return this.LIZJ;
            }

            @Override // X.C17CV
            public final C17D6 getState() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.C17CV
            public final void LIZLLL() {
                C17D6 state = getState();
                if (state instanceof C17D5) {
                    ((C17D5) state).LIZIZ.LJ = false;
                    this.LIZIZ.LIZLLL.LIZ();
                }
            }

            @Override // X.C17CV
            public final void LJ(AbstractC21029917Be event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.transition(event, null);
            }

            @Override // X.C17CV
            public final void LIZJ(long j) {
                C17D6 state = getState();
                if (state instanceof C17D7) {
                    C17E3 c17e3 = ((C17D7) state).LIZIZ;
                    c17e3.LIZ = j;
                    c17e3.LIZIZ = true;
                    C17BK c17bk2 = this.LIZIZ;
                    c17bk2.getClass();
                    C17BM c17bm = c17bk2.LIZJ;
                    int iCoerceAtLeast = (int) (RangesKt___RangesKt.coerceAtLeast(C946800adX.LIZ() - c17e3.LIZ, 0L) / 1000);
                    c17bm.LIZJ = iCoerceAtLeast;
                    c17bm.LIZLLL = true;
                    c17bm.LIZIZ.LJ(iCoerceAtLeast, c17bm.LIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(stateMachineLIZ, "stateMachine");
                Intrinsics.checkNotNullParameter(c17bk, "stateClock");
                Intrinsics.checkNotNullParameter(onlineListCallback, "onlineListCallback");
                this.LIZ = stateMachineLIZ;
                this.LIZIZ = c17bk;
                this.LIZJ = onlineListCallback;
            }
        });
        this.LIZLLL = c17b1;
        c17bk.LJ = new InterfaceC21037017Dx(stateMachineLIZ, c17b1) { // from class: X.17BQ
            public final StateMachine<C17D6, AbstractC21029917Be, C17DC> LIZ;
            public final C17B1 LIZIZ;

            @Override // X.InterfaceC21037017Dx
            public final void LIZ() {
                C17B1 c17b12 = this.LIZIZ;
                c17b12.LIZ(c17b12.LJIILJJIL);
            }

            @Override // X.InterfaceC21037017Dx
            public final boolean LIZIZ() {
                C17D5 c17d5;
                C21033717Cq c21033717Cq;
                C17D6 c17d6LIZIZ = this.LIZ.LIZIZ();
                if ((c17d6LIZIZ instanceof C17D5) && (c17d5 = (C17D5) c17d6LIZIZ) != null && (c21033717Cq = c17d5.LIZIZ) != null) {
                    return c21033717Cq.LJ;
                }
                return false;
            }

            @Override // X.InterfaceC21037017Dx
            public final void LIZJ() {
                C17B1 c17b12 = this.LIZIZ;
                c17b12.getClass();
                c17b12.LJFF(new C21035117De(c17b12.LIZLLL()));
            }

            {
                Intrinsics.checkNotNullParameter(stateMachineLIZ, "stateMachine");
                Intrinsics.checkNotNullParameter(c17b1, "presenter");
                this.LIZ = stateMachineLIZ;
                this.LIZIZ = c17b1;
            }
        };
    }
}
