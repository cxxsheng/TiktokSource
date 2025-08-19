package X;

import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309280Bxb {
    public final InterfaceC2398871Iok LIZ;
    public final StateMachine<AbstractC2398781Iob, AbstractC283060AwP, AbstractC2398861Ioj> LIZIZ;

    public C309280Bxb(C281590Au2 flowAction) {
        Intrinsics.checkNotNullParameter(flowAction, "flowAction");
        this.LIZ = flowAction;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 36));
    }

    public final void LIZJ(AbstractC283060AwP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.LIZIZ.transition(event, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dis10.stateMachine.RoomStateMachine", "tra6", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Function0 function0, boolean z) {
        if (z) {
            function0.invoke();
        }
    }

    public static void LIZIZ(boolean z, AbstractC283060AwP abstractC283060AwP, Function1 function1) {
        if (z) {
            Intrinsics.checkNotNull(abstractC283060AwP, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.chatroom.distribution.stateMachine.RoomStateMachine.invokeFun");
            function1.invoke(abstractC283060AwP);
        }
    }
}
