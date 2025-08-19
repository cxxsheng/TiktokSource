package com.bytedance.android.btm.api.depend;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes47.dex */
public interface IExecutorDepend {
    ExecutorService getCPUExecutor();

    ExecutorService getIOExecutor();

    ScheduledExecutorService getScheduledExecutor();

    ExecutorService getSerialExecutor();
}
