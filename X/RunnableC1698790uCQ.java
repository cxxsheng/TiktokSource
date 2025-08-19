package X;

import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* renamed from: X.0uCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1698790uCQ implements Runnable {
    public static final RunnableC1698790uCQ a = new RunnableC1698790uCQ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1698830uCU.LIZ = true;
        CopyOnWriteArrayList<AbstractC1698820uCT> copyOnWriteArrayList = PlayletBootSchedule.LIZ;
        ToolsExtKt.runInUIThread(AFLambdaS331S0000000_33.get$arr$(748));
        QExecutor.INSTANCE.LIZIZ().post(RunnableC1698800uCR.a);
    }
}
