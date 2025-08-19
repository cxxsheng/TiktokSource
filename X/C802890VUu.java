package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0VUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802890VUu {
    public final ConcurrentHashMap<String, C802900VUv> LIZ = new ConcurrentHashMap<>();
    public volatile boolean LIZIZ;

    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C802900VUv c802900VUvRemove = this.LIZ.remove(eventName);
        if (this.LIZ.isEmpty() && this.LIZIZ) {
            EventBus.getDefault().unregister(this);
            this.LIZIZ = false;
        }
        if (c802900VUvRemove == null) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(C779490UbA c779490UbA) {
        C0UPQ c0upq;
        if (c779490UbA != null && (c0upq = c779490UbA.LIZ) != null) {
            ConcurrentHashMap<String, C802900VUv> concurrentHashMap = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C802900VUv> entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), c0upq.LIZ)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value != null) {
                    arrayList.add(value);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C802900VUv c802900VUv = (C802900VUv) it2.next();
                String str = c779490UbA.LIZIZ;
                if (str != null && str.length() != 0) {
                    if (Intrinsics.areEqual(c779490UbA.LIZIZ, c802900VUv.LIZIZ)) {
                        c802900VUv.LIZ.LIZ(c0upq);
                    }
                } else {
                    c802900VUv.LIZ.LIZ(c0upq);
                }
            }
        }
    }

    public static void LIZ(C0UPQ messageEvent, String str) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        EventBus.getDefault().post(new C779490UbA(messageEvent, str));
    }
}
