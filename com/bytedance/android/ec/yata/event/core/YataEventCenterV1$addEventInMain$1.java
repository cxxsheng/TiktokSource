package com.bytedance.android.ec.yata.event.core;

import X.C0E62;
import X.C0E67;
import X.C1774450wAS;
import X.C1F1Y;
import X.InterfaceC20318814Vr;
import X.InterfaceC363500E6v;
import com.bytedance.android.ec.yata.common.executor.YataExecutor;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS34S1400000_7;
import kotlin.jvm.internal.ALambdaS575S0200000_50;

/* loaded from: classes53.dex */
public final class YataEventCenterV1$addEventInMain$1 {
    public final /* synthetic */ YataEventCenterV1 LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ InterfaceC20318814Vr LIZJ;
    public final /* synthetic */ Function0 LIZLLL;
    public final /* synthetic */ C0E62 LJ;

    public final void LIZ() {
        this.LJ.LJJIJIIJI(C0E67.LIZIZ(true, true, "event_control_flow=block", null, 56));
        C1F1Y c1f1yLJIL = this.LJ.LJIL();
        if (c1f1yLJIL != null) {
            c1f1yLJIL.onEventFinish(this.LJ);
        }
        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIJ.LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.onEventFinish(this.LJ);
        }
        this.LIZLLL.invoke();
    }

    public final void LIZIZ() {
        this.LJ.LJJIJIIJI(C0E67.LIZIZ(false, true, "event_control_flow=cancel_failed", null, 56));
        C1F1Y c1f1yLJIL = this.LJ.LJIL();
        if (c1f1yLJIL != null) {
            c1f1yLJIL.onEventFinish(this.LJ);
        }
        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIJ.LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.onEventFinish(this.LJ);
        }
        this.LIZLLL.invoke();
    }

    public final void LIZJ() {
        this.LJ.LJJIJIIJI(C0E67.LIZJ(false, null, null, 7));
        C1F1Y c1f1yLJIL = this.LJ.LJIL();
        if (c1f1yLJIL != null) {
            c1f1yLJIL.onEventFinish(this.LJ);
        }
        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIJ.LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.onEventFinish(this.LJ);
        }
        this.LIZLLL.invoke();
    }

    public final void LIZLLL(C0E62 c0e62, Map<String, ? extends Object> map) {
        YataEventCenterV1 yataEventCenterV1 = this.LIZ;
        String str = this.LIZIZ;
        InterfaceC20318814Vr interfaceC20318814Vr = this.LIZJ;
        ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, c0e62, 17);
        yataEventCenterV1.getClass();
        C1774450wAS c1774450wAS = new C1774450wAS(yataEventCenterV1.LJIIJ, str, interfaceC20318814Vr, map);
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS224S1100000_50 aLambdaS224S1100000_50 = new ALambdaS224S1100000_50(str, c0e62, 4);
        yaTaLog.getClass();
        YaTaLog.LJI("EventCenter", aLambdaS224S1100000_50);
        YataExecutor yataExecutor = yataEventCenterV1.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute-event-");
        sb.append(str);
        yataExecutor.LIZIZ(StringBuilderCache.release(sb), new ALambdaS34S1400000_7(yataEventCenterV1, c1774450wAS, c0e62, str, aLambdaS575S0200000_50, 0));
    }

    public YataEventCenterV1$addEventInMain$1(YataEventCenterV1 yataEventCenterV1, String str, InterfaceC20318814Vr interfaceC20318814Vr, Function0 function0, C0E62 c0e62) {
        this.LIZ = yataEventCenterV1;
        this.LIZIZ = str;
        this.LIZJ = interfaceC20318814Vr;
        this.LIZLLL = function0;
        this.LJ = c0e62;
    }
}
