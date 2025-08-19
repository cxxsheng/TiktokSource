package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0IGM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGM {
    public static final TransmitThreadPoolExecutor LIZ = new TransmitThreadPoolExecutor(0, 3, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public static TransmitHandler LIZIZ;
    public static PthreadHandlerThreadV2 LIZJ;
}
