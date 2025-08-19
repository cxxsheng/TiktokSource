package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsRecord;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HostResolveJob;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1A3W, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3W {
    public final LRUCache<String, DnsRecord> LIZ = new LRUCache<>(100);
    public final ConcurrentMap<String, DnsRecord> LIZIZ = new ConcurrentHashMap();
    public final ConcurrentMap<String, Future<Void>> LIZJ = new ConcurrentHashMap();
    public final ConcurrentMap<String, Future<Void>> LIZLLL = new ConcurrentHashMap();
    public final ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> LJ = new ConcurrentHashMap();
    public final ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> LJFF = new ConcurrentHashMap();
    public final ConcurrentSkipListSet<String> LJI = new ConcurrentSkipListSet<>();
    public final AtomicInteger LJII = new AtomicInteger(0);
    public final AtomicInteger LJIIIIZZ = new AtomicInteger(0);
    public NetworkUtils.NetworkType LJIIIZ = NetworkUtils.NetworkType.NONE;
    public final Handler LJIIJ;

    public final boolean LJFF(String str) {
        return ((ConcurrentHashMap) this.LIZJ).containsKey(str);
    }

    public final DnsRecord LIZJ(String str) {
        DnsRecord dnsRecordLIZIZ;
        synchronized (this.LIZ.map()) {
            dnsRecordLIZIZ = this.LIZ.LIZIZ(str);
        }
        return dnsRecordLIZIZ;
    }

    public final Future<Void> LIZLLL(String str) {
        if (((ConcurrentHashMap) this.LIZJ).containsKey(str)) {
            return (Future) ((ConcurrentHashMap) this.LIZJ).get(str);
        }
        return null;
    }

    public final DnsRecord LJ(String str) {
        if (((ConcurrentHashMap) this.LIZIZ).containsKey(str)) {
            return (DnsRecord) ((ConcurrentHashMap) this.LIZIZ).get(str);
        }
        return null;
    }

    public final void LJII(String str) {
        DnsRecord dnsRecordLIZJ = LIZJ(str);
        if (dnsRecordLIZJ != null) {
            if (C1A3U.LJ().b.get()) {
                QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 10);
                QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 12);
            } else {
                QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 13);
            }
            synchronized (this.LIZ.map()) {
                this.LIZ.LIZLLL(str);
            }
        }
    }

    public final void LJIIIIZZ(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (((ConcurrentHashMap) this.LJ).containsKey(host)) {
            ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(host)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(host)).isEmpty()) {
                ((ConcurrentHashMap) this.LJ).remove(host);
            }
        }
    }

    public final void LJIIIZ(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (((ConcurrentHashMap) this.LJFF).containsKey(host)) {
            ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJFF).get(host)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJFF).get(host)).isEmpty()) {
                ((ConcurrentHashMap) this.LJFF).remove(host);
            }
        }
    }

    public final boolean LJIIJ(HostResolveJob hostResolveJob) {
        if (((ConcurrentHashMap) this.LJ).containsKey(hostResolveJob.getHost())) {
            if (((ConcurrentSkipListSet) ((ConcurrentHashMap) this.LJ).get(hostResolveJob.getHost())).contains(hostResolveJob)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1A3W(WeakHandler weakHandler) {
        this.LJIIJ = weakHandler;
    }

    public final void LJI(Context context) {
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context);
        if (networkType != this.LJIIIZ) {
            Logger.debug();
            synchronized (this.LIZ.map()) {
                for (Map.Entry<String, DnsRecord> entry : this.LIZ.map().entrySet()) {
                    if (entry != null) {
                        if (C1A3U.LJ().b.get()) {
                            DnsRecord value = entry.getValue();
                            QmiHandler.removeMessages2(value.LJFF, 10);
                            QmiHandler.removeMessages2(value.LJFF, 12);
                        } else {
                            QmiHandler.removeMessages2(entry.getValue().LJFF, 13);
                        }
                    }
                }
                this.LIZ.LIZ();
            }
            for (Map.Entry entry2 : ((ConcurrentHashMap) this.LIZIZ).entrySet()) {
                if (entry2 != null) {
                    QmiHandler.removeMessages2(((DnsRecord) entry2.getValue()).LJFF, 11);
                }
            }
            ((ConcurrentHashMap) this.LIZIZ).clear();
            if (networkType != NetworkUtils.NetworkType.NONE) {
                C1A3U.LJ().LIZIZ(DnsRecord.CacheStaleReason.CACHE_STALE_NETCHANGED);
                C1A3U.LJ().getClass();
                C1A3U.LJIIJ();
            }
        }
        this.LJIIIZ = networkType;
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

    public final void LIZIZ(String str, DnsRecord dnsRecord) {
        DnsRecord dnsRecordLJ = LJ(str);
        if (dnsRecordLJ != null) {
            QmiHandler.removeMessages2(dnsRecordLJ.LJFF, 11);
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = dnsRecord;
        messageObtain.what = 11;
        dnsRecord.LIZ(messageObtain);
        dnsRecord.LJFF.sendMessageDelayed(messageObtain, C1A3U.LJ().g.get() * 1000);
        ((ConcurrentHashMap) this.LIZIZ).put(str, dnsRecord);
    }
}
