package X;

import android.os.MessageQueue;
import com.bytedance.locallife.biz.perf.PoiDynamicComponentLynxOptExperiment;
import com.bytedance.locallife.biz.perf.PoiPredecodeExperimentV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494120osJ implements MessageQueue.IdleHandler {
    public final String LIZ;
    public final String LIZIZ;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0osI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> listLIZIZ;
                List<String> listLIZIZ2;
                ArrayList arrayList = new ArrayList();
                C1494120osJ c1494120osJ = this.a;
                arrayList.addAll(PoiPredecodeExperimentV2.LIZJ(c1494120osJ.LIZ, c1494120osJ.LIZIZ));
                String page = c1494120osJ.LIZ;
                String bizCode = c1494120osJ.LIZIZ;
                Intrinsics.checkNotNullParameter(page, "page");
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                C1494080osF c1494080osFLIZIZ = PoiPredecodeExperimentV2.LIZIZ(page, bizCode);
                if ((!c1494080osFLIZIZ.LIZ()) || (listLIZIZ = c1494080osFLIZIZ.LIZIZ()) == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listLIZIZ);
                RunnableC1494260osX runnableC1494260osX = new RunnableC1494260osX(arrayList, false);
                ScheduledExecutorService scheduledExecutorService = runnableC1494260osX.d;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                scheduledExecutorService.schedule(runnableC1494260osX, 0L, timeUnit);
                ArrayList arrayList2 = new ArrayList();
                C1494120osJ c1494120osJ2 = this.a;
                arrayList2.addAll(PoiDynamicComponentLynxOptExperiment.LIZJ(c1494120osJ2.LIZ, c1494120osJ2.LIZIZ));
                String page2 = c1494120osJ2.LIZ;
                String bizCode2 = c1494120osJ2.LIZIZ;
                Intrinsics.checkNotNullParameter(page2, "page");
                Intrinsics.checkNotNullParameter(bizCode2, "bizCode");
                C1494080osF c1494080osFLIZIZ2 = PoiDynamicComponentLynxOptExperiment.LIZIZ(page2, bizCode2);
                if ((!c1494080osFLIZIZ2.LIZ()) || (listLIZIZ2 = c1494080osFLIZIZ2.LIZIZ()) == null) {
                    listLIZIZ2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(listLIZIZ2);
                RunnableC1494260osX runnableC1494260osX2 = new RunnableC1494260osX(arrayList2, true);
                runnableC1494260osX2.d.schedule(runnableC1494260osX2, 0L, timeUnit);
            }
        });
        return false;
    }

    public C1494120osJ(String page, String bizCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.LIZ = page;
        this.LIZIZ = bizCode;
    }
}
