package X;

import com.dispatchersdk.httpdns.DnsResult;
import com.dispatchersdk.httpdns.HttpDns;
import com.dispatchersdk.sdk.DnsResult;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import okhttp3.Dns;

/* renamed from: X.1A3N, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3N implements Dns {
    public static volatile C1A3N LIZ;

    @Override // okhttp3.Dns
    public final List<InetAddress> lookup(String str) throws ExecutionException, InterruptedException, TimeoutException {
        int size;
        int size2;
        System.currentTimeMillis();
        C1A3M.LIZIZ();
        C1A3O.LIZ().getClass();
        DnsResult httpDnsResultForHostSyncBlock = HttpDns.getService().getHttpDnsResultForHostSyncBlock(str);
        if (httpDnsResultForHostSyncBlock == null) {
            return Dns.SYSTEM.lookup(str);
        }
        com.dispatchersdk.sdk.DnsResult dnsResult = new com.dispatchersdk.sdk.DnsResult();
        dnsResult.LIZ = httpDnsResultForHostSyncBlock.ipv4List;
        dnsResult.LIZIZ = httpDnsResultForHostSyncBlock.ipv6List;
        DnsResult.Source.values();
        httpDnsResultForHostSyncBlock.source.ordinal();
        ArrayList arrayList = new ArrayList();
        List<String> list = dnsResult.LIZ;
        int i = 0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        List<String> list2 = dnsResult.LIZIZ;
        if (list2 == null) {
            size2 = 0;
        } else {
            size2 = list2.size();
        }
        int i2 = 0;
        while (true) {
            if (i >= size && i2 >= size2) {
                return arrayList;
            }
            if (i2 < size2) {
                arrayList.add(InetAddress.getByName(dnsResult.LIZIZ.get(i2)));
                i2++;
            }
            if (i < size) {
                arrayList.add(InetAddress.getByName(dnsResult.LIZ.get(i)));
                i++;
            }
        }
    }
}
