package X;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.071j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18372071j implements InterfaceC2266981DhV {
    public static final C18372071j LIZ = new C18372071j();
    public static final ConcurrentHashMap<Long, WeakReference<InterfaceC18388071z>> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC2266981DhV
    public final void release() {
        Iterator<Map.Entry<Long, WeakReference<InterfaceC18388071z>>> it = LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC18388071z interfaceC18388071z = it.next().getValue().get();
            if (interfaceC18388071z != null) {
                interfaceC18388071z.release();
            }
        }
        LIZIZ.clear();
    }

    public final InterfaceC18388071z LIZ(long j) {
        WeakReference<InterfaceC18388071z> weakReference = LIZIZ.get(Long.valueOf(j));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
