package com.bytedance.android.livesdk.init;

import X.C2285241EQd;
import X.C2285251EQe;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

@Task(businessInfo = "WTO_TaskManagerInitTask", value = 4)
/* loaded from: classes46.dex */
public class TaskManagerInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        return Arrays.asList(0);
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        C2285251EQe c2285251EQe = new C2285251EQe();
        Executor executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new SimpleThreadFactory("live-work-threads", true));
        if (executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool == null) {
            executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = C2285241EQd.LIZJ;
        }
        c2285251EQe.LIZ = executorCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        C2285241EQd c2285241EQdLIZIZ = C2285241EQd.LIZIZ();
        c2285241EQdLIZIZ.getClass();
        c2285241EQdLIZIZ.LIZIZ = c2285251EQe.LIZ;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "TaskManager_init_handlerMain");
        c2285241EQdLIZIZ.LIZ = true;
    }
}
