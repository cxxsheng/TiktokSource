package X;

import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Coe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2245931Coe implements Runnable {
    public static final RunnableC2245931Coe a = new RunnableC2245931Coe();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        NoticeInnerPushManager.INSTANCE.observeAntiAddictionState();
    }
}
