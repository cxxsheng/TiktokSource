package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0ear, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098900ear {
    public static VEEditor LIZ;
    public static final PthreadHandlerThreadV2 LIZIZ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ve-async-utils");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        LIZIZ = pthreadHandlerThreadV2;
    }
}
