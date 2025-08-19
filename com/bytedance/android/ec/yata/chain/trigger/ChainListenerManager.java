package com.bytedance.android.ec.yata.chain.trigger;

import X.C1GLK;
import X.C1GLM;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS882S0100000_51;

/* loaded from: classes48.dex */
public final class ChainListenerManager implements C1GLM {
    public final List<C1GLM> LIZ = new ArrayList();

    @Override // X.C1GLM
    public final void LIZ(C1GLK c1glk) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(c1glk, 12);
        yaTaLog.getClass();
        YaTaLog.LJI("ChainListenerManager", aLambdaS882S0100000_51);
        C1GLM c1glm = c1glk.LIZLLL.LIZ.LJII;
        if (c1glm != null) {
            c1glm.LIZ(c1glk);
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C1GLM) it.next()).LIZ(c1glk);
        }
    }

    @Override // X.C1GLM
    public final void LIZIZ(C1GLK c1glk) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(c1glk, 11);
        yaTaLog.getClass();
        YaTaLog.LJI("ChainListenerManager", aLambdaS882S0100000_51);
        C1GLM c1glm = c1glk.LIZLLL.LIZ.LJII;
        if (c1glm != null) {
            c1glm.LIZIZ(c1glk);
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C1GLM) it.next()).LIZIZ(c1glk);
        }
    }

    @Override // X.C1GLM
    public void onEventFinish(EventContext eventContext) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(eventContext, 13);
        yaTaLog.getClass();
        YaTaLog.LJI("ChainListenerManager", aLambdaS882S0100000_51);
        C1GLM c1glm = eventContext.LJIIIZ.LIZLLL.LIZ.LJII;
        if (c1glm != null) {
            c1glm.onEventFinish(eventContext);
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C1GLM) it.next()).onEventFinish(eventContext);
        }
    }

    @Override // X.C1GLM
    public void onEventStart(EventContext eventContext) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(eventContext, 14);
        yaTaLog.getClass();
        YaTaLog.LJI("ChainListenerManager", aLambdaS882S0100000_51);
        C1GLM c1glm = eventContext.LJIIIZ.LIZLLL.LIZ.LJII;
        if (c1glm != null) {
            c1glm.onEventStart(eventContext);
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C1GLM) it.next()).onEventStart(eventContext);
        }
    }
}
