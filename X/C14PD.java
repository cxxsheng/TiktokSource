package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$stopRecord$2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14PD, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PD implements Runnable {
    public static final C14PD a = new C14PD();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        FirstScreenCoverDisplayManager$stopRecord$2.AnonymousClass1 anonymousClass1 = FirstScreenCoverDisplayManager.LJI;
        if (anonymousClass1 != null) {
            QmiHandler.removeCallbacks2(FirstScreenCoverDisplayManager.LIZJ, anonymousClass1);
            FirstScreenCoverDisplayManager.LJI = null;
        }
    }
}
