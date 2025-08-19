package X;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0pFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508490pFU {
    public static final ConcurrentHashMap<Integer, WeakReference<InterfaceC1508510pFW>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(int i, String str) {
        InterfaceC1508510pFW interfaceC1508510pFW;
        WeakReference<InterfaceC1508510pFW> weakReference = LIZ.get(Integer.valueOf(i));
        if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
            interfaceC1508510pFW.onFailed(str);
        }
    }
}
