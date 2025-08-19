package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21688019nX {
    public static final ConcurrentHashMap<String, InterfaceC21688219nZ> LIZ;

    static {
        ConcurrentHashMap<String, InterfaceC21688219nZ> concurrentHashMap = new ConcurrentHashMap<>();
        C21688119nY c21688119nY = new InterfaceC21688219nZ() { // from class: X.19nY
            @Override // X.InterfaceC21688219nZ
            public final void LIZ() {
            }
        };
        concurrentHashMap.put("default", c21688119nY);
        concurrentHashMap.put("light", c21688119nY);
        LIZ = concurrentHashMap;
    }
}
