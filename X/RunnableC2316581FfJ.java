package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.effectplatform.task.BaseTask;
import java.util.LinkedHashMap;

/* renamed from: X.1FfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2316581FfJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2316561FfH a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2316841Ffj interfaceC2316841FfjRemove;
        long jLongValue;
        C2316561FfH c2316561FfH = this.a;
        c2316561FfH.LJI.LIZ();
        if (c2316561FfH.LJ.isEmpty()) {
            interfaceC2316841FfjRemove = null;
        } else {
            interfaceC2316841FfjRemove = c2316561FfH.LJ.remove(0);
        }
        c2316561FfH.LJI.LIZIZ();
        if (interfaceC2316841FfjRemove == null) {
            return;
        }
        if (this.a.LJII.LIZIZ() > 0) {
            this.a.LJII.LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) this.a.LJIIIZ).get(interfaceC2316841FfjRemove.getId());
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jLongValue;
        interfaceC2316841FfjRemove.LIZIZ(jCurrentTimeMillis2);
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TaskManager][新接口][开始][");
        sb.append(interfaceC2316841FfjRemove.getId());
        sb.append("][TAG: ");
        sb.append(interfaceC2316841FfjRemove.getTag());
        sb.append("][等待: ");
        sb.append(jCurrentTimeMillis2);
        sb.append("][线程ID: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        this.a.LIZLLL.put(interfaceC2316841FfjRemove.getId(), interfaceC2316841FfjRemove);
        interfaceC2316841FfjRemove.run();
        this.a.LIZLLL.remove(interfaceC2316841FfjRemove.getId());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TaskManager][新接口][结束][");
        sb2.append(interfaceC2316841FfjRemove.getId());
        sb2.append("][TAG: ");
        sb2.append(interfaceC2316841FfjRemove.getTag());
        sb2.append("][耗时: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(']');
        C2318031Fhe.LIZJ("JKL", StringBuilderCache.release(sb2));
        C2316561FfH c2316561FfH2 = this.a;
        if (c2316561FfH2.LJFF.contains(interfaceC2316841FfjRemove)) {
            c2316561FfH2.LJFF.remove(interfaceC2316841FfjRemove);
            c2316561FfH2.LJ.add(interfaceC2316841FfjRemove);
            if (interfaceC2316841FfjRemove instanceof BaseTask) {
                ((BaseTask) interfaceC2316841FfjRemove).LIZLLL = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[TaskManager][暂停][重新加入到等待队列][");
            sb3.append(interfaceC2316841FfjRemove.getId());
            sb3.append(']');
            C2318031Fhe.LIZ("JKL", StringBuilderCache.release(sb3));
            c2316561FfH2.LIZJ.execute(new RunnableC2316581FfJ(c2316561FfH2));
        }
    }

    public RunnableC2316581FfJ(C2316561FfH c2316561FfH) {
        this.a = c2316561FfH;
    }
}
