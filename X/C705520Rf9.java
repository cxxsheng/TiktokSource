package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0Rf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705520Rf9 {
    public static final PthreadHandlerThreadV2 LIZ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AVUtilThread");
        LIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
    }
}
