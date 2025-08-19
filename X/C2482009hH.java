package X;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2482009hH {
    public static final /* synthetic */ C2482009hH LIZ = new C2482009hH();
    public static final AtomicInteger LIZIZ = new AtomicInteger(1000000);
    public static final C02RH LIZJ = new C02RH(new ConcurrentHashMap());

    public static void LIZ(MessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        C02RH c02rh = LIZJ;
        String messageMethod = messageType.getWsMethod();
        c02rh.getClass();
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        if (c02rh.b.get(messageMethod) == null) {
            c02rh.put(Integer.valueOf(LIZIZ.getAndIncrement()), messageType.getWsMethod());
        }
    }
}
