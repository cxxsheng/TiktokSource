package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dispatchersdk.httpdns.DnsRecord;
import com.dispatchersdk.httpdns.HostResolveJob;
import com.dispatchersdk.httpdns.HttpDns;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1A3J, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3J {
    public static final /* synthetic */ int LJIIL = 0;
    public final C698102hE<String, DnsRecord> LIZ = new C698102hE<>();
    public final ConcurrentMap<String, DnsRecord> LIZIZ = new ConcurrentHashMap();
    public final ConcurrentMap<String, Future<Void>> LIZJ = new ConcurrentHashMap();
    public final ConcurrentMap<String, Future<Void>> LIZLLL = new ConcurrentHashMap();
    public final ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> LJ = new ConcurrentHashMap();
    public final ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> LJFF = new ConcurrentHashMap();
    public final ConcurrentSkipListSet<String> LJI = new ConcurrentSkipListSet<>();
    public final AtomicInteger LJII = new AtomicInteger(0);
    public final AtomicInteger LJIIIIZZ = new AtomicInteger(0);
    public int LJIIIZ = -1;
    public final C1A3D LJIIJ = new BroadcastReceiver() { // from class: X.1A3D
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.content.Context r11, android.content.Intent r12) {
            /*
                Method dump skipped, instructions count: 351
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1A3D.LIZ(android.content.Context, android.content.Intent):void");
        }
    };
    public final HandlerC636740OrV LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1A3D] */
    public C1A3J() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0OrV
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    if (message != null && (message.obj instanceof C1A3J) && message.what == 10) {
                        this.r.LJIIIIZZ.set(0);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HostResolveManager_<init>_mHandler");
        this.LJIIJJI = (HandlerC636740OrV) transmitHandler;
    }

    public final boolean LJ(String str) {
        return ((ConcurrentHashMap) this.LIZJ).containsKey(str);
    }

    public final boolean LJFF(String str) {
        return ((ConcurrentHashMap) this.LIZLLL).containsKey(str);
    }

    public final DnsRecord LIZIZ(String str) {
        DnsRecord dnsRecordLIZIZ;
        synchronized (this.LIZ.LIZJ()) {
            dnsRecordLIZIZ = this.LIZ.LIZIZ(str);
        }
        return dnsRecordLIZIZ;
    }

    public final Future<Void> LIZJ(String str) {
        if (((ConcurrentHashMap) this.LIZJ).containsKey(str)) {
            return (Future) ((ConcurrentHashMap) this.LIZJ).get(str);
        }
        return null;
    }

    public final DnsRecord LIZLLL(String str) {
        if (((ConcurrentHashMap) this.LIZIZ).containsKey(str)) {
            return (DnsRecord) ((ConcurrentHashMap) this.LIZIZ).get(str);
        }
        return null;
    }

    public final void LJI(String str) {
        DnsRecord dnsRecordLIZIZ = LIZIZ(str);
        if (dnsRecordLIZIZ != null) {
            if (HttpDns.getService().isHttpDnsPrefer().get()) {
                QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 0);
                QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 2);
            } else {
                QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 3);
            }
            synchronized (this.LIZ.LIZJ()) {
                this.LIZ.LJ(str);
            }
        }
    }

    public final void LJII(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (((ConcurrentHashMap) this.LJ).containsKey(host)) {
            ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(host)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(host)).isEmpty()) {
                ((ConcurrentHashMap) this.LJ).remove(host);
            }
        }
    }

    public final void LJIIIIZZ(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (((ConcurrentHashMap) this.LJFF).containsKey(host)) {
            ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJFF).get(host)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJFF).get(host)).isEmpty()) {
                ((ConcurrentHashMap) this.LJFF).remove(host);
            }
        }
    }

    public final boolean LJIIIZ(HostResolveJob hostResolveJob) {
        if (((ConcurrentHashMap) this.LJ).containsKey(hostResolveJob.getHost())) {
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(hostResolveJob.getHost())).contains(hostResolveJob)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final synchronized void LIZ(String str, HostResolveJob hostResolveJob) {
        if (((ConcurrentHashMap) this.LJ).containsKey(str)) {
            ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(str)).add(hostResolveJob);
        } else {
            ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
            concurrentSkipListSet.add(hostResolveJob);
            ((ConcurrentHashMap) this.LJ).put(str, concurrentSkipListSet);
        }
    }
}
