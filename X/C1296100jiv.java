package X;

import android.os.RemoteException;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296100jiv {
    public final ReferenceQueue<Object> LIZ = new ReferenceQueue<>();
    public final ConcurrentHashMap<PhantomReference<Object>, Pair<InterfaceC2269841Dm7, Long>> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(InterfaceC2269841Dm7 interfaceC2269841Dm7, Object obj, long j) {
        int i;
        synchronized (this.LIZ) {
            HashMap map = new HashMap();
            while (true) {
                PhantomReference phantomReference = (PhantomReference) this.LIZ.poll();
                if (phantomReference == null) {
                    break;
                }
                Pair<InterfaceC2269841Dm7, Long> pairRemove = this.LIZIZ.remove(phantomReference);
                if (pairRemove != null) {
                    ArrayList arrayList = (ArrayList) map.get(pairRemove.first);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put((InterfaceC2269841Dm7) pairRemove.first, arrayList);
                    }
                    arrayList.add((Long) pairRemove.second);
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                InterfaceC2269841Dm7 interfaceC2269841Dm72 = (InterfaceC2269841Dm7) entry.getKey();
                if (interfaceC2269841Dm72 != null) {
                    ArrayList arrayList2 = (ArrayList) entry.getValue();
                    if (!arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            int i3 = i2 + 1024;
                            if (i3 > size) {
                                i = size - i2;
                            } else {
                                i = 1024;
                            }
                            try {
                                interfaceC2269841Dm72.LJJLL(arrayList2.subList(i2, i + i2));
                            } catch (RemoteException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.bdp87", "gc", "android/os/RemoteException", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("iCallback.gc catch exception, process exist=");
                                sb.append(interfaceC2269841Dm72.asBinder().isBinderAlive());
                                BdpLogger.e("IPC_BdpCallbackGc", StringBuilderCache.release(sb), e);
                            }
                            i2 = i3;
                        }
                    }
                }
            }
        }
        this.LIZIZ.put(new PhantomReference<>(obj, this.LIZ), Pair.create(interfaceC2269841Dm7, Long.valueOf(j)));
    }
}
