package com.alibaba.gaiax.utils;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class ThreadPoolUtils {
    public static final ThreadPoolUtils INSTANCE = new ThreadPoolUtils();

    public final ThreadPoolExecutor newSingleThreadPool() {
        return new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }
}
