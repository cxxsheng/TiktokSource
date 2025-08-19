package X;

import com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0rh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1602450rh2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DanmakuCarnivalManager a;

    public RunnableC1602450rh2(DanmakuCarnivalManager danmakuCarnivalManager) {
        this.a = danmakuCarnivalManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.x.transition(DanmakuCarnivalManager.Event.StartEnd.INSTANCE, null);
    }
}
