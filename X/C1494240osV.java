package X;

import android.os.MessageQueue;
import com.ss.android.ugc.aweme.poi.experiment.PoiDynamicComponentLynxOptExperiment;
import com.ss.android.ugc.aweme.poi.experiment.PoiPredecodeExperimentV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494240osV implements MessageQueue.IdleHandler {
    public final String LIZ;
    public final String LIZIZ;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0osR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> listLIZIZ;
                ArrayList arrayList = new ArrayList();
                C1494240osV c1494240osV = this.a;
                arrayList.addAll(PoiPredecodeExperimentV2.LIZLLL(c1494240osV.LIZ, c1494240osV.LIZIZ));
                arrayList.addAll(PoiPredecodeExperimentV2.LIZJ(c1494240osV.LIZ, c1494240osV.LIZIZ));
                RunnableC1494250osW runnableC1494250osW = new RunnableC1494250osW(arrayList, true, false);
                ScheduledExecutorService scheduledExecutorService = runnableC1494250osW.e;
                long j = runnableC1494250osW.d;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                scheduledExecutorService.schedule(runnableC1494250osW, j, timeUnit);
                ArrayList arrayList2 = new ArrayList();
                C1494240osV c1494240osV2 = this.a;
                arrayList2.addAll(PoiDynamicComponentLynxOptExperiment.LIZJ(c1494240osV2.LIZ, c1494240osV2.LIZIZ));
                String page = c1494240osV2.LIZ;
                String bizCode = c1494240osV2.LIZIZ;
                Intrinsics.checkNotNullParameter(page, "page");
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                C1494210osS c1494210osSLIZIZ = PoiDynamicComponentLynxOptExperiment.LIZIZ(page, bizCode);
                if ((!c1494210osSLIZIZ.LIZ()) || (listLIZIZ = c1494210osSLIZIZ.LIZIZ()) == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(listLIZIZ);
                RunnableC1494250osW runnableC1494250osW2 = new RunnableC1494250osW(arrayList2, true, true);
                runnableC1494250osW2.e.schedule(runnableC1494250osW2, runnableC1494250osW2.d, timeUnit);
            }
        });
        return false;
    }

    public C1494240osV(String page, String bizCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.LIZ = page;
        this.LIZIZ = bizCode;
    }
}
