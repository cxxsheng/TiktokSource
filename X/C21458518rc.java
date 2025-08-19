package X;

import Y.ARunnableS380S0100000_44;
import com.GlobalProxyLancet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21458518rc {
    public static InterfaceC21460018rr LIZIZ;
    public static final C21458518rc LIZ = new C21458518rc();
    public static final CopyOnWriteArrayList<InterfaceC21459818rp> LIZJ = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<Class<?>, AbstractC21459318rk> LIZLLL = new ConcurrentHashMap<>();
    public static final ExecutorService LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public final void onReceiveEvent(AbstractC21459318rk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ.submit(new ARunnableS380S0100000_44(event, 90));
    }

    public static void LIZ(InterfaceC21459818rp handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZJ.add(handler);
        for (AbstractC21459318rk event : LIZLLL.values()) {
            Intrinsics.checkNotNullExpressionValue(event, "event");
            handler.LIZ(event);
        }
    }
}
