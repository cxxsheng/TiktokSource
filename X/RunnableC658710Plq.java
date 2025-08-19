package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Plq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC658710Plq implements Runnable {
    public static final RunnableC658710Plq a = new RunnableC658710Plq();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ALogger.i("KtvThemeControl", "KTV房间背景已加载好并展示");
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0Pm3
        });
    }
}
