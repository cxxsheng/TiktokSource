package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.14d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class ThreadFactoryC20349014d3 implements ThreadFactory {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TransmitThread transmitThread = new TransmitThread(runnable, this.a);
        transmitThread.setDaemon(this.b);
        return transmitThread;
    }

    public ThreadFactoryC20349014d3(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}
