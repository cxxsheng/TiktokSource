package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.state.StateMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909680Zff {
    public final List<Function1<AbstractC909660Zfd<? extends C2236651CZg, ? extends C1CZV, ? extends C2237591CbC>, Unit>> LIZ = new ArrayList();
    public final StateMachine<C2236651CZg, C1CZV, C2237591CbC> LIZIZ;

    public final C2236651CZg LIZ() {
        C2236651CZg c2236651CZg = this.LIZIZ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(c2236651CZg, "get(...)");
        return c2236651CZg;
    }

    public C909680Zff() {
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 296);
        StateMachine.GraphBuilder graphBuilder = new StateMachine.GraphBuilder(null);
        aLambdaS932S0100000_48.invoke(graphBuilder);
        try {
            STATE state = graphBuilder.LIZ;
            if (state != 0) {
                this.LIZIZ = new StateMachine<>(new C909670Zfe(state, MapsKt__MapsKt.toMap(graphBuilder.LIZIZ), CollectionsKt___CollectionsKt.toList(graphBuilder.LIZJ)));
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.sta3.StateMachine$GraphBuilder", "bu", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            throw new IllegalStateException("StateMachine Initial state must not be null");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(C909680Zff c909680Zff, C1CZV event) {
        AbstractC909660Zfd abstractC909660ZfdLIZIZ;
        c909680Zff.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        StateMachine<C2236651CZg, C1CZV, C2237591CbC> stateMachine = c909680Zff.LIZIZ;
        stateMachine.getClass();
        synchronized (stateMachine) {
            Object obj = stateMachine.LIZIZ.get();
            Intrinsics.checkNotNull(obj);
            abstractC909660ZfdLIZIZ = stateMachine.LIZIZ(obj, event);
            if (abstractC909660ZfdLIZIZ instanceof C909650Zfc) {
                stateMachine.LIZIZ.set(((C909650Zfc) abstractC909660ZfdLIZIZ).LIZJ);
            }
        }
        try {
            Iterator it = stateMachine.LIZ.LIZJ.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(abstractC909660ZfdLIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.sta3.sta22", "nootra6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (abstractC909660ZfdLIZIZ instanceof C909650Zfc) {
            C909650Zfc c909650Zfc = (C909650Zfc) abstractC909660ZfdLIZIZ;
            STATE state = c909650Zfc.LIZ;
            try {
                Iterator it2 = ((ArrayList) stateMachine.LIZ(state).LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((Function2) it2.next()).invoke(state, event);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pay.sta3.sta22", "nooexi", "java/lang/Throwable", ProfileManager.VERSION);
            }
            STATE state2 = c909650Zfc.LIZJ;
            try {
                Iterator it3 = ((ArrayList) stateMachine.LIZ(state2).LIZ).iterator();
                while (it3.hasNext()) {
                    ((Function2) it3.next()).invoke(state2, event);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.pay.sta3.sta22", "nooen", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
