package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20464814vj {
    public final Map<String, WeakReference<ExecutorService>> LIZ = new HashMap();
    public final Map<ThreadPoolType, AtomicInteger> LIZIZ = new HashMap();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((HashMap) this.LIZ).entrySet()) {
            String str = (String) entry.getKey();
            if (((Reference) entry.getValue()).get() != null) {
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) ((Reference) entry.getValue()).get();
                sb.append("pool=");
                sb.append(str);
                sb.append(", core.size=");
                sb.append(threadPoolExecutor.getCorePoolSize());
                sb.append(", pool.size=");
                sb.append(threadPoolExecutor.getPoolSize());
                sb.append(", largest.pool.size=");
                sb.append(threadPoolExecutor.getLargestPoolSize());
                sb.append(", queue.size=");
                sb.append(threadPoolExecutor.getQueue().size());
                sb.append(", task.count=");
                sb.append(threadPoolExecutor.getTaskCount());
                sb.append(", task.completed.count=");
                sb.append(threadPoolExecutor.getCompletedTaskCount());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int largestPoolSize = 0;
        int taskCount = 0;
        for (Map.Entry entry : ((HashMap) this.LIZ).entrySet()) {
            String str = (String) entry.getKey();
            if (((Reference) entry.getValue()).get() != null) {
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) ((Reference) entry.getValue()).get();
                if (str.equals(ThreadPoolType.IO.name())) {
                    jSONObject.put("immediate_pool_largest_size", threadPoolExecutor.getLargestPoolSize());
                    jSONObject.put("immediate_pool_task_count", threadPoolExecutor.getTaskCount());
                    jSONObject.put("immediate_pool_queue_size", threadPoolExecutor.getQueue().size());
                } else if (str.equals(ThreadPoolType.DEFAULT.name())) {
                    jSONObject.put("normal_pool_largest_size", threadPoolExecutor.getLargestPoolSize());
                    jSONObject.put("normal_pool_task_count", threadPoolExecutor.getTaskCount());
                    jSONObject.put("normal_pool_queue_size", threadPoolExecutor.getQueue().size());
                } else if (str.equals(ThreadPoolType.BACKGROUND.name())) {
                    jSONObject.put("background_pool_largest_size", threadPoolExecutor.getLargestPoolSize());
                    jSONObject.put("background_pool_task_count", threadPoolExecutor.getTaskCount());
                    jSONObject.put("background_pool_queue_size", threadPoolExecutor.getQueue().size());
                } else if (str.contains(ThreadPoolType.FIXED.name())) {
                    jSONObject.put("fixed_pool_largest_size", threadPoolExecutor.getLargestPoolSize() + jSONObject.optInt("fixed_pool_largest_size"));
                    jSONObject.put("fixed_pool_task_count", threadPoolExecutor.getTaskCount() + jSONObject.optInt("fixed_pool_task_count"));
                    jSONObject.put("fixed_pool_queue_size", threadPoolExecutor.getQueue().size() + jSONObject.optInt("fixed_pool_queue_size"));
                } else if (str.contains(ThreadPoolType.SCHEDULED.name())) {
                    jSONObject.put("schedule_pool_largest_size", threadPoolExecutor.getLargestPoolSize() + jSONObject.optInt("schedule_pool_largest_size"));
                    jSONObject.put("schedule_pool_task_count", threadPoolExecutor.getTaskCount() + jSONObject.optInt("schedule_pool_task_count"));
                    jSONObject.put("schedule_pool_queue_size", threadPoolExecutor.getQueue().size() + jSONObject.optInt("schedule_pool_queue_size"));
                } else if (str.contains(ThreadPoolType.SERIAL.name())) {
                    jSONObject.put("serial_pool_largest_size", threadPoolExecutor.getLargestPoolSize() + jSONObject.optInt("serial_pool_largest_size"));
                    jSONObject.put("serial_pool_task_count", threadPoolExecutor.getTaskCount() + jSONObject.optInt("serial_pool_task_count"));
                    jSONObject.put("serial_pool_queue_size", threadPoolExecutor.getQueue().size() + jSONObject.optInt("serial_pool_queue_size"));
                }
                largestPoolSize += threadPoolExecutor.getLargestPoolSize();
                taskCount = (int) (taskCount + threadPoolExecutor.getTaskCount());
            }
        }
        jSONObject.put("total_thread_count", largestPoolSize);
        jSONObject.put("total_task_count", taskCount);
        return jSONObject;
    }
}
