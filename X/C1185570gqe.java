package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.settings.SearchMemoryMonitorSettings;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185570gqe {
    public static void LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (SearchMemoryMonitorSettings.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final C1185580gqf c1185580gqf = new C1185580gqf(C1185610gqi.LJI);
            C1185610gqi.LJFF.put(Long.valueOf(jCurrentTimeMillis), c1185580gqf);
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0gqg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1185580gqf c1185580gqf2 = c1185580gqf;
                    Context context = AppContextManager.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNullParameter(context, "context");
                    MemoryInfo memory = PerfCollectUtils.getMemory(context);
                    Intrinsics.checkNotNullExpressionValue(memory, "getMemory(...)");
                    MemoryInfo memoryInfo = new C1185580gqf(memory).LIZ;
                    c1185580gqf2.getClass();
                    Intrinsics.checkNotNullParameter(memoryInfo, "<set-?>");
                    c1185580gqf2.LIZ = memoryInfo;
                }
            });
            intent.putExtra("record_memory_timestamp", jCurrentTimeMillis);
        }
    }
}
