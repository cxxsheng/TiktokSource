package X;

import com.GlobalProxyLancet;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.0z9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1889390z9q {
    public static final ScheduledExecutorService mIoBoundExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(2, new PriorityThreadFactory(10, "FrescoDelayIoBoundExecutor", true));
}
