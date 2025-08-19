package X;

import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.push.settings.PushOnlineSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HZJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0HZT a;

    @Override // java.lang.Runnable
    public final void run() {
        PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(this.a.LIZ, PushOnlineSettings.class);
        if (pushOnlineSettings != null && pushOnlineSettings.LJIIZILJ()) {
            PushServiceManager.get().getIRedBadgeExternalService().removeCount(this.a.LIZ);
        }
    }

    public C0HZJ(C0HZT c0hzt) {
        this.a = c0hzt;
    }
}
