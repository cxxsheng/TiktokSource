package com.bytedance.android.livesdk.init;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.initialize.IWTOTask;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@Task(businessInfo = "WTO_LiveMergedTask", value = MotionEventCompat.AXIS_GENERIC_2)
/* loaded from: classes37.dex */
public final class LiveMergedTask extends AbsTask {
    public final List<IWTOTask> mergedTask;

    public final List<IWTOTask> getMergedTask() {
        return this.mergedTask;
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        Iterator<T> it = this.mergedTask.iterator();
        while (it.hasNext()) {
            ((IWTOTask) it.next()).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveMergedTask(List<? extends IWTOTask> mergedTask) {
        Intrinsics.checkNotNullParameter(mergedTask, "mergedTask");
        this.mergedTask = mergedTask;
    }
}
