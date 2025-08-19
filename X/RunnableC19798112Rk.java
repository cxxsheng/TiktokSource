package X;

import com.bytedance.scx.core.ISCXGameProxy;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19798112Rk implements Runnable {
    public static final RunnableC19798112Rk a = new RunnableC19798112Rk();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.LIZ("WorldActivity", "useRealSurfaceJob run");
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJJIIJ();
        }
    }
}
