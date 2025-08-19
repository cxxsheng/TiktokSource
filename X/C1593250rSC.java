package X;

import android.os.HandlerThread;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593250rSC {
    public static PthreadHandlerThreadV2 LIZ;
    public static final int LIZIZ;

    static {
        int i;
        if (ResCacheOpt.getEnabled()) {
            i = 0;
        } else {
            i = -2;
        }
        LIZIZ = i;
    }

    public static HandlerThread LIZ() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = LIZ;
        if (pthreadHandlerThreadV2 != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV2)) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = LIZ;
            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
            return pthreadHandlerThreadV22;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV23 = LIZ;
        if (pthreadHandlerThreadV23 != null) {
            pthreadHandlerThreadV23.quit();
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV24 = new PthreadHandlerThreadV2("publicScreenRender", LIZIZ);
        LIZ = pthreadHandlerThreadV24;
        ThreadMethodProxy.start(pthreadHandlerThreadV24);
        PthreadHandlerThreadV2 pthreadHandlerThreadV25 = LIZ;
        Intrinsics.checkNotNull(pthreadHandlerThreadV25);
        return pthreadHandlerThreadV25;
    }
}
