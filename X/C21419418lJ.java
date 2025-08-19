package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.18lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21419418lJ implements InterfaceC21419518lK {
    public long LIZ;
    public final List<RunnableC21756919ye> LIZIZ = Collections.synchronizedList(new ArrayList());

    public final void LIZ(RunnableC21756919ye runnableC21756919ye) {
        this.LIZIZ.remove(runnableC21756919ye);
    }

    public final void LIZIZ(RunnableC21756919ye runnableC21756919ye) {
        this.LIZ++;
        this.LIZIZ.add(runnableC21756919ye);
        TransmitThread transmitThread = new TransmitThread(runnableC21756919ye);
        transmitThread.setDaemon(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NanoHttpd Request Processor (#");
        sb.append(this.LIZ);
        sb.append(")");
        ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
        ThreadMethodProxy.start(transmitThread);
    }
}
