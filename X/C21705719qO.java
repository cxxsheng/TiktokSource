package X;

import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.19qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21705719qO {
    public static InterfaceC21707819qj LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(true);

    public static void onEvent(JSONObject jSONObject) {
        synchronized (C21705719qO.class) {
            InterfaceC21707819qj interfaceC21707819qj = LIZ;
            if (interfaceC21707819qj == null) {
                return;
            }
            interfaceC21707819qj.onEvent(jSONObject);
        }
    }
}
