package X;

import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1F8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306021F8b implements IExecutorDepend {
    @Override // com.bytedance.android.btm.api.depend.IExecutorDepend
    public final ExecutorService getCPUExecutor() {
        return ThreadPoolHelper.getDefaultExecutor();
    }

    @Override // com.bytedance.android.btm.api.depend.IExecutorDepend
    public final ExecutorService getIOExecutor() {
        return ThreadPoolHelper.getIOExecutor();
    }

    @Override // com.bytedance.android.btm.api.depend.IExecutorDepend
    public final ScheduledExecutorService getScheduledExecutor() {
        return ThreadPoolHelper.getScheduledExecutor();
    }

    @Override // com.bytedance.android.btm.api.depend.IExecutorDepend
    public final ExecutorService getSerialExecutor() {
        return ThreadPoolHelper.getSerialExecutor();
    }
}
