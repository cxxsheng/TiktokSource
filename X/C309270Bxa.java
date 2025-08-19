package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309270Bxa {
    public final InterfaceC2398771Ioa LIZ;
    public final String LIZIZ;
    public final StateMachine<AbstractC2398631IoM, AbstractC283120AwV, AbstractC2398691IoS> LIZJ;

    public C309270Bxa(C282620Avh flowAction) {
        Intrinsics.checkNotNullParameter(flowAction, "flowAction");
        this.LIZ = flowAction;
        this.LIZIZ = "LiveDistributionStateMachine";
        this.LIZJ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 19));
    }

    public final void LIZIZ(AbstractC283120AwV abstractC283120AwV) {
        if (abstractC283120AwV instanceof C282870Aw6) {
            C282870Aw6 c282870Aw6 = (C282870Aw6) abstractC283120AwV;
            this.LIZ.LIZIZ(c282870Aw6.LIZJ, c282870Aw6.LIZIZ);
            return;
        }
        if (!(abstractC283120AwV instanceof C282850Aw4)) {
            return;
        }
        C282850Aw4 c282850Aw4 = (C282850Aw4) abstractC283120AwV;
        this.LIZ.LIZIZ(c282850Aw4.LIZJ, c282850Aw4.LIZIZ);
    }

    public final void LIZJ(AbstractC283120AwV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.LIZJ.transition(event, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dis10.liv556", "tra6", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transition error, ");
            sb.append(e.getMessage());
            ALogger.i(str, StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(Function0 function0, boolean z) {
        if (z) {
            function0.invoke();
        }
    }
}
