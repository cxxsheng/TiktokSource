package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0nAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428770nAu {
    public final ConcurrentHashMap<String, AtomicInteger> LIZ = new ConcurrentHashMap<>();
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public final TransmitHandler LIZJ;

    public C1428770nAu() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "StateObserver$ImitateRedisEngine_<init>_mainExecutor");
        this.LIZJ = transmitHandler;
    }
}
