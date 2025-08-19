package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0uxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1728000uxX implements Runnable {
    public static final RunnableC1728000uxX a = new RunnableC1728000uxX();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PlatformAbility.LIZIZ.getSearch().initByteSyncSdk();
    }
}
