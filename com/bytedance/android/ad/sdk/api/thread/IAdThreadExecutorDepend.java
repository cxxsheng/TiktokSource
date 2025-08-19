package com.bytedance.android.ad.sdk.api.thread;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;

/* loaded from: classes26.dex */
public interface IAdThreadExecutorDepend {
    TransmitHandler LIZ();

    ExecutorService getCPUThreadExecutor();

    ExecutorService getIOThreadExecutor();

    ExecutorService getNormalThreadExecutor();
}
