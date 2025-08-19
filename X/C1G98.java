package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1G98, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G98 extends CountDownLatch {
    @Override // java.util.concurrent.CountDownLatch
    public final void countDown() {
        super.countDown();
        String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("countDown size  ");
        sb.append(getCount());
        sb.append(' ');
        ALogger.i(log_tag, StringBuilderCache.release(sb));
    }

    public C1G98(int i) {
        super(i);
        String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("completionLatch  init size  ");
        sb.append(getCount());
        ALogger.i(log_tag, StringBuilderCache.release(sb));
    }
}
