package X;

import java.util.HashMap;
import java.util.Observable;

/* renamed from: X.14bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341414bp extends Observable {
    public static volatile C20341414bp LIZ;

    public static C20341414bp LIZ() {
        if (LIZ == null) {
            synchronized (C20341414bp.class) {
                if (LIZ == null) {
                    LIZ = new C20341414bp();
                }
            }
        }
        return LIZ;
    }

    public final void LIZIZ(long j, long j2, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("sent_bytes", Long.valueOf(j));
        map.put("received_bytes", Long.valueOf(j2));
        map.put("content_type", str2);
        map.put("request_log", str3);
        setChanged();
        notifyObservers(map);
    }
}
