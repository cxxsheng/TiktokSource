package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275250jBI {
    public static final LinkedList<C1275240jBH> LIZ = new LinkedList<>();
    public static final LinkedList<C1275270jBK> LIZIZ = new LinkedList<>();

    static {
        ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId();
    }

    public static void LIZ(C1275240jBH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.LIZ();
        if (event instanceof C1275270jBK) {
            C1275270jBK c1275270jBK = (C1275270jBK) event;
            if (LIZIZ.size() <= 8) {
                C0ITO.LIZJ.post(new ARunnableS363S0100000_27(c1275270jBK, 100));
                return;
            }
            return;
        }
        if (LIZ.size() <= 8) {
            C0ITO.LIZJ.post(new ARunnableS363S0100000_27(event, 101));
        }
    }
}
