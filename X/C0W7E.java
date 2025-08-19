package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0W7E, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7E {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("spm_logger"));
    public static PthreadHandlerThreadV2 LIZIZ;
    public static TransmitHandler LIZJ;
}
