package X;

import java.util.HashMap;
import java.util.Observable;

/* renamed from: X.14bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341314bo extends Observable {
    public static volatile C20341314bo LIZ;

    public static C20341314bo LIZ() {
        if (LIZ == null) {
            synchronized (C20341314bo.class) {
                if (LIZ == null) {
                    LIZ = new C20341314bo();
                }
            }
        }
        return LIZ;
    }

    public final void LIZIZ(String str, long j, long j2, boolean z) {
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("sent_bytes", Long.valueOf(j));
        map.put("received_bytes", Long.valueOf(j2));
        map.put("is_heartbeat_frame", Boolean.valueOf(z));
        setChanged();
        notifyObservers(map);
    }
}
