package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.netecho.Netecho;
import com.bytedance.netecho.result.TcpDetectResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bVZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980300bVZ implements InterfaceC980320bVb {
    public final HashMap<String, C959670ayI> LIZ;
    public final HashMap<String, HashMap<String, Object>> LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.concurrent.CountDownLatch] */
    @Override // X.InterfaceC980320bVb
    public final C980310bVa LIZ() throws InterruptedException {
        NetworkState networkState;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CountDownLatch(this.LIZ.size());
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new ConcurrentHashMap();
        for (final Map.Entry<String, C959670ayI> entry : this.LIZ.entrySet()) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0bVW
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        TcpDetectResult tcpDetectResultDetectTcp = Netecho.INSTANCE.detectTcp(((C959670ayI) entry.getValue()).LIZ, ((C959670ayI) entry.getValue()).LIZIZ, this.LIZJ);
                        ((ConcurrentHashMap) objectRef2.element).put(entry.getKey(), tcpDetectResultDetectTcp);
                        if (tcpDetectResultDetectTcp.getSuccess()) {
                            booleanRef.element = true;
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            }));
        }
        try {
            ((CountDownLatch) objectRef.element).await(this.LIZJ + 1000, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.n.ob.subtask.TCPSubTask", "doDetect", "java/lang/Exception", ProfileManager.VERSION);
        }
        boolean z = booleanRef.element;
        for (Map.Entry entry2 : ((ConcurrentHashMap) objectRef2.element).entrySet()) {
            HashMap<String, Object> map = this.LIZIZ.get(entry2.getKey());
            if (map != null) {
                map.put("tcp_result", entry2.getValue());
            }
        }
        boolean z2 = !z;
        if (z) {
            networkState = NetworkState.NETWORK_GOOD;
        } else {
            networkState = NetworkState.NO_NETWORK;
        }
        return new C980310bVa(z2, networkState);
    }

    public C980300bVZ(HashMap<String, C959670ayI> map, HashMap<String, HashMap<String, Object>> map2, long j) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = j;
    }
}
