package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.livesdk.effect.EffectUpdateHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@Task(businessInfo = "WTO_EffectUpdateTask", value = 12)
/* loaded from: classes37.dex */
public final class EffectUpdateTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        return CollectionsKt__CollectionsKt.arrayListOf(6);
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        new EffectUpdateHelper().initEffect();
    }
}
