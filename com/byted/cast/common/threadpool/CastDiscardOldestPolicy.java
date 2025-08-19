package com.byted.cast.common.threadpool;

import com.byted.cast.common.ContextManager;
import java.util.HashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class CastDiscardOldestPolicy extends ThreadPoolExecutor.DiscardOldestPolicy {
    @Override // java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy, java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) throws JSONException {
        super.rejectedExecution(runnable, threadPoolExecutor);
        HashMap map = new HashMap();
        map.put("executor", threadPoolExecutor.toString());
        ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
        if (threadFactory instanceof CastThreadFactory) {
            map.put("taskName", ((CastThreadFactory) threadFactory).getNamePrefix());
        }
        ContextManager.getMonitor(null).sendToMetricEvent("bytecast_threadpool_discard_oldest_policy_error", map);
    }
}
