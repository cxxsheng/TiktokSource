package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.CallbackRequest;
import com.bytedance.bdp.bdpbase.ipc.MethodInvoker;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1DmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class BinderC2269871DmA extends AbstractBinderC2269851Dm8 {
    public final /* synthetic */ C2270041DmR a;

    public BinderC2269871DmA(C2270041DmR c2270041DmR) {
        this.a = c2270041DmR;
    }

    @Override // X.InterfaceC2269841Dm7
    public final Response LJJI(CallbackRequest callbackRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ICallback#callback request=");
        sb.append(callbackRequest.LIZIZ());
        BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
        C2269901DmD c2269901DmD = this.a.LIZIZ;
        c2269901DmD.getClass();
        long j = callbackRequest.d;
        String str = callbackRequest.a;
        String str2 = callbackRequest.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('-');
        sb2.append(j);
        sb2.append('-');
        sb2.append(str2);
        MethodInvoker methodInvoker = c2269901DmD.LIZIZ.get(StringBuilderCache.release(sb2));
        if (methodInvoker == null) {
            String str3 = String.format("The callback method '%s' you call was not exist!", callbackRequest.LIZ());
            BdpLogger.e("IPC_ClientInvoker", str3);
            return new Response(j, null, str3, true, 404);
        }
        return methodInvoker.LIZ(callbackRequest.c.b, j, true, false, callbackRequest.LIZ());
    }

    @Override // X.InterfaceC2269841Dm7
    public final void LJJLL(List<Long> list) {
        C2269901DmD c2269901DmD = this.a.LIZIZ;
        c2269901DmD.getClass();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                long jLongValue = list.get(i).longValue();
                synchronized (c2269901DmD.LIZJ) {
                    if (!c2269901DmD.LIZJ.isEmpty()) {
                        Set<String> set = c2269901DmD.LIZJ.get(Long.valueOf(jLongValue));
                        if (set != null && !set.isEmpty()) {
                            Iterator<String> it = set.iterator();
                            while (it.hasNext()) {
                                c2269901DmD.LIZIZ.remove(it.next());
                            }
                            set.clear();
                        }
                        c2269901DmD.LIZJ.remove(Long.valueOf(jLongValue));
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset callback method size ");
            sb.append(c2269901DmD.LIZIZ.size());
            BdpLogger.i("IPC_ClientInvoker", StringBuilderCache.release(sb));
        }
    }
}
