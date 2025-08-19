package com.bytedance.android.livesdk.init;

import Y.ARunnableS170S0000000_49;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IIMService;
import java.util.LinkedList;
import java.util.List;

@Task(businessInfo = "WTO_IMProxyInitTask", value = 13)
/* loaded from: classes46.dex */
public class IMProxyInitTask extends AbsTask {
    public static /* synthetic */ void lambda$run$0() {
        ((IIMService) ServiceManager.getService(IIMService.class)).initServiceProxy();
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        MainThreadPostUtils.LIZIZ(new ARunnableS170S0000000_49(1));
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(10);
        linkedList.add(0);
        linkedList.add(2);
        return linkedList;
    }
}
