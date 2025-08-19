package X;

import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.ss.android.ugc.aweme.openplatform.auth.BulletAuthLynxCard;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1558590qYI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BulletAuthLynxCard a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public RunnableC1558590qYI(BulletAuthLynxCard bulletAuthLynxCard, int i, int i2) {
        this.a = bulletAuthLynxCard;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ILynxKitViewService iLynxKitViewService = this.a.LIZLLL;
        if (iLynxKitViewService != null) {
            iLynxKitViewService.updateScreenMetrics(this.b, this.c);
        }
    }
}
