package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.0I5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC464980I5d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC465070I5m a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ C0I54 c;

    @Override // java.lang.Runnable
    public final void run() {
        if (C0HQY.LJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前线程为: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
        }
        AbstractC465070I5m abstractC465070I5m = this.a;
        if (abstractC465070I5m == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append("executeWorker# worker is null, return.");
            C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb2));
            return;
        }
        C0HOD c0hod = abstractC465070I5m.LIZLLL;
        if (c0hod != null) {
            abstractC465070I5m.LIZLLL = null;
            C0I54.g.LIZIZ(this.c.a.LIZ).LIZIZ(c0hod);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.a.LIZIZ());
            sb3.append("executeWorker# networkReadyListener is not null, remove ");
            C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb3));
        }
        AbstractC465070I5m abstractC465070I5m2 = this.a;
        if (abstractC465070I5m2.LIZJ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.a.LIZIZ());
            sb4.append("executeWorker# 主动停止工作，直接返回");
            C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb4));
            return;
        }
        C464970I5c c464970I5c = new C464970I5c(this);
        if (!C0HMC.LJFF(abstractC465070I5m2.LJ.LIZ)) {
            C464880I4t c464880I4tLIZ = abstractC465070I5m2.LJ.LIZ();
            if (c464880I4tLIZ.LJFF <= 0) {
                c464880I4tLIZ.LJFF = 60000L;
            }
            long j = c464880I4tLIZ.LJFF;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(abstractC465070I5m2.LIZIZ());
            sb5.append("当前无网络，每隔");
            sb5.append(j);
            sb5.append("s 重试");
            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb5));
            c464970I5c.LIZ(new C465100I5p(WorkerStatusEnum.ERROR_NET_NOT_READY, 0L, j));
            return;
        }
        long jLongValue = abstractC465070I5m2.LIZ.longValue() + abstractC465070I5m2.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        abstractC465070I5m2.LJ.getClass();
        if (jLongValue > 100 + jCurrentTimeMillis) {
            long j2 = jLongValue - jCurrentTimeMillis;
            String str = simpleDateFormat.format(new Date(jLongValue));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(abstractC465070I5m2.LIZIZ());
            sb6.append("未到轮询间隔，下次工作时间为:");
            sb6.append(str);
            C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb6));
            c464970I5c.LIZIZ(new C465100I5p(WorkerStatusEnum.SUCCESS_NOT_BEEN_REACHED_POLLING_TIME, j2, 0L));
            return;
        }
        C465100I5p c465100I5p = new C465100I5p();
        if (jLongValue > jCurrentTimeMillis + 1000) {
            return;
        }
        try {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(abstractC465070I5m2.LIZIZ());
            sb7.append("==============Worker入口，当前线程============");
            sb7.append(ThreadMethodProxy.currentThread().getName());
            C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb7));
            abstractC465070I5m2.LJI(new C464990I5e(abstractC465070I5m2, c465100I5p, c464970I5c, simpleDateFormat));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.BaseWorker", "dowor", "java/lang/Exception", ProfileManager.VERSION);
            abstractC465070I5m2.LIZJ = true;
            c465100I5p.LJFF = e;
            c465100I5p.LIZ = false;
            c465100I5p.LJ = WorkerStatusEnum.ERROR_WORKER_EXECUTE_EXCEPTION;
            c464970I5c.LIZ(c465100I5p);
        }
    }

    public RunnableC464980I5d(C0I54 c0i54, AbstractC465070I5m abstractC465070I5m, Integer num) {
        this.c = c0i54;
        this.a = abstractC465070I5m;
        this.b = num;
    }
}
