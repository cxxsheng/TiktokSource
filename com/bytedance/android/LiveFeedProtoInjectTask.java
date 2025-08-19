package com.bytedance.android;

import com.bytedance.android.live.annotation.AutoRegisterTask;
import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOThreadType;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@AutoRegisterTask(lockPeriod = false, name = "LiveFeedProtoInjectTask")
/* loaded from: classes47.dex */
public final class LiveFeedProtoInjectTask implements IWTOSingleTask {
    @Override // com.bytedance.android.live.initialize.IWTOTask
    public String taskBusinessInfo() {
        return "WTO_LiveFeedProtoInjectTask";
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public int taskID() {
        return 29;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public void run() {
        LiveFeedContext.feedProtoInit();
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public WTOExecutePeriod taskExecutePeriod() {
        return WTOExecutePeriod.LAUNCH.INSTANCE;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public WTOPriorityType taskPriorityType() {
        return WTOPriorityType.SCHEDULE;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public WTOThreadType taskThreadType() {
        return WTOThreadType.WorkerThread;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public boolean cancelable() {
        return IWTOSingleTask.DefaultImpls.cancelable(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public boolean isEffective() {
        return IWTOSingleTask.DefaultImpls.isEffective(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public List<Integer> taskCategoryList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.initialize.IWTOSingleTask
    public List<Integer> taskDependencies() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
