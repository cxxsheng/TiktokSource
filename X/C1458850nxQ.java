package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.AppStateObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.FloatWindowStyleObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.state.StateMachine;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.BallTouchListener;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.RoomStateTouchListener;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458850nxQ {
    public final C1458800nxL LIZ;
    public final StateMachine<AbstractC1456370ntQ, AbstractC1459050nxk, AbstractC1458910nxW> LIZIZ;

    public final AbstractC1456370ntQ LIZ() {
        AbstractC1456370ntQ abstractC1456370ntQ = this.LIZIZ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(abstractC1456370ntQ, "get(...)");
        return abstractC1456370ntQ;
    }

    public C1458850nxQ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C1458800nxL(context, this);
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 48);
        StateMachine.GraphBuilder graphBuilder = new StateMachine.GraphBuilder(null);
        aLambdaS914S0100000_30.invoke(graphBuilder);
        STATE state = graphBuilder.LIZ;
        if (state != 0) {
            this.LIZIZ = new StateMachine<>(new C909910Zg2(state, MapsKt__MapsKt.toMap(graphBuilder.LIZIZ), CollectionsKt___CollectionsKt.toList(graphBuilder.LIZJ)));
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    public final void LIZIZ(Object source, final AbstractC1459050nxk event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof C1456480ntb) && !(event instanceof C1456470nta)) {
            if (!(event instanceof C1456460ntZ) && !(event instanceof C1456490ntc) && !(event instanceof C1456500ntd)) {
                if (event instanceof C1456970nuO) {
                    if (!(source instanceof FloatWindowStyleObserver)) {
                        return;
                    }
                } else if (!(source instanceof BallTouchListener) && !(source instanceof RoomStateTouchListener) && !(source instanceof FullPanelTouchListener) && !(source instanceof C1458850nxQ)) {
                    return;
                }
            } else if (!(source instanceof AppStateObserver)) {
                return;
            }
        } else if (!(source instanceof C1456430ntW)) {
            return;
        }
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Zg4
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC909960Zg7 abstractC909960Zg7LIZIZ;
                FloatWindowDebugLog.LIZIZ("UIStateMachine", String.valueOf(event));
                StateMachine<AbstractC1456370ntQ, AbstractC1459050nxk, AbstractC1458910nxW> stateMachine = this.LIZIZ;
                AbstractC1459050nxk event2 = event;
                stateMachine.getClass();
                Intrinsics.checkNotNullParameter(event2, "event");
                synchronized (stateMachine) {
                    Object obj = stateMachine.LIZIZ.get();
                    Intrinsics.checkNotNull(obj);
                    abstractC909960Zg7LIZIZ = stateMachine.LIZIZ(obj, event2);
                    if (abstractC909960Zg7LIZIZ instanceof C909940Zg5) {
                        stateMachine.LIZIZ.set(((C909940Zg5) abstractC909960Zg7LIZIZ).LIZJ);
                    }
                }
                try {
                    Iterator it = stateMachine.LIZ.LIZJ.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(abstractC909960Zg7LIZIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.gam.fl.sta3.sta22", "nootra6", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (abstractC909960Zg7LIZIZ instanceof C909940Zg5) {
                    C909940Zg5 c909940Zg5 = (C909940Zg5) abstractC909960Zg7LIZIZ;
                    STATE state = c909940Zg5.LIZ;
                    try {
                        Iterator it2 = ((ArrayList) stateMachine.LIZ(state).LIZIZ).iterator();
                        while (it2.hasNext()) {
                            ((Function2) it2.next()).invoke(state, event2);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.l.bro.bg.gam.fl.sta3.sta22", "nooexi", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    STATE state2 = c909940Zg5.LIZJ;
                    try {
                        Iterator it3 = ((ArrayList) stateMachine.LIZ(state2).LIZ).iterator();
                        while (it3.hasNext()) {
                            ((Function2) it3.next()).invoke(state2, event2);
                        }
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.l.bro.bg.gam.fl.sta3.sta22", "nooen", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
