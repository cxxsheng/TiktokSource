package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0HKU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKU {
    public static LinkedBlockingQueue<C0HKV> LIZ = new LinkedBlockingQueue<>(10);

    public static void LIZIZ(C0HKV c0hkv) {
        if (LIZ == null) {
            LIZ = new LinkedBlockingQueue<>(10);
        }
        try {
            if (LIZ.size() == 10) {
                LIZ.take();
            }
            LIZ.put(c0hkv);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.per1.mon.AnrEntryManager", "putAnr", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LIZ(C0HKV c0hkv) {
        LinkedBlockingQueue<C0HKV> linkedBlockingQueue = LIZ;
        if (linkedBlockingQueue != null && !linkedBlockingQueue.isEmpty()) {
            StringBuilder sb = new StringBuilder(c0hkv.a);
            ArrayList arrayList = new ArrayList();
            Iterator<C0HKV> it = LIZ.iterator();
            while (it.hasNext()) {
                C0HKV next = it.next();
                if (next != null) {
                    arrayList.add(next);
                }
            }
            Collections.sort(arrayList);
            int iMin = Math.min(3, arrayList.size());
            for (int i = 0; i < iMin - 1; i++) {
                if (arrayList.get(i) != null) {
                    sb.append("\n");
                    sb.append(((C0HKV) arrayList.get(i)).a);
                }
            }
            return sb.toString();
        }
        return c0hkv.a;
    }
}
