package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTask;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788310UpO {
    public final Map<Long, AigcBackgroundImageGenerateTask> LIZ;
    public final List<Long> LIZIZ;
    public final List<Long> LIZJ;

    public C788310UpO(Map<Long, AigcBackgroundImageGenerateTask> initTaskMap) {
        Intrinsics.checkNotNullParameter(initTaskMap, "initTaskMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.LIZJ = arrayList2;
        linkedHashMap.clear();
        arrayList.clear();
        arrayList2.clear();
        for (Map.Entry<Long, AigcBackgroundImageGenerateTask> entry : initTaskMap.entrySet()) {
            LIZ(entry.getKey().longValue(), entry.getValue());
        }
    }

    public final void LIZ(long j, AigcBackgroundImageGenerateTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.put(Long.valueOf(j), task);
        int status = task.getStatus();
        if (status == LiveEffectApi.AigcTaskStatus.RUNNING.getValue()) {
            this.LIZIZ.add(Long.valueOf(j));
            return;
        }
        if (status == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
            this.LIZJ.add(Long.valueOf(j));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal task status: ");
        sb.append(task.getStatus());
        ALogger.e("LiveEffectAigcTaskManager", StringBuilderCache.release(sb));
    }
}
