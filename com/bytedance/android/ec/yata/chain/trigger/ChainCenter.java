package com.bytedance.android.ec.yata.chain.trigger;

import X.C1GLH;
import X.C1GLJ;
import X.C1GLK;
import X.C1GLP;
import X.C1GLQ;
import X.C363770E7w;
import X.InterfaceC1757550vjC;
import X.InterfaceC20326114Ym;
import android.os.Handler;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class ChainCenter {
    public final C363770E7w LIZ;

    public ChainCenter(C363770E7w c363770E7w) {
        this.LIZ = c363770E7w;
    }

    public final void LIZ(C1GLJ c1glj) {
        C1GLQ c1glq;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        C1GLK c1glk = new C1GLK(new C1GLH(c1glj, jCurrentTimeMillis, string, new LinkedHashMap()), null);
        C1GLP c1glp = this.LIZ.LJII;
        if (c1glp == null || (c1glq = c1glp.LIZ(c1glk)) == null) {
            c1glq = new C1GLQ(false);
        }
        if (c1glq.LIZ) {
            this.LIZ.LJFF.LIZIZ(c1glk);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(c1glk, 10);
            yaTaLog.getClass();
            YaTaLog.LJI("ChainCenter", aLambdaS882S0100000_51);
            return;
        }
        final ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, c1glk, 0);
        if (c1glk.LIZIZ) {
            Lazy lazy = this.LIZ.LIZLLL;
            KProperty[] kPropertyArr = C363770E7w.LJIIIZ;
            ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.07nK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(aLambdaS576S0200000_51.invoke(), "invoke(...)");
                }
            });
            return;
        }
        aLambdaS576S0200000_51.invoke();
    }

    public final void LIZIZ(C1GLK c1glk, List<? extends InterfaceC1757550vjC> list) {
        for (InterfaceC1757550vjC interfaceC1757550vjC : list) {
            if (interfaceC1757550vjC != null) {
                InterfaceC20326114Ym interfaceC20326114YmLIZJ = this.LIZ.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execute-event-");
                sb.append(c1glk.LIZLLL.LIZ.LIZ);
                sb.append('-');
                sb.append(interfaceC1757550vjC.getEventName());
                interfaceC20326114YmLIZJ.LIZIZ(StringBuilderCache.release(sb), new ALambdaS324S0300000_51(this, c1glk, interfaceC1757550vjC, 0));
            }
        }
        this.LIZ.LIZJ().LIZLLL();
    }
}
