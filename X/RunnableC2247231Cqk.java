package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Cqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2247231Cqk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IMGreetCardView a;
    public final /* synthetic */ User b;

    public RunnableC2247231Cqk(IMGreetCardView iMGreetCardView, User user) {
        this.a = iMGreetCardView;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.getMTagLayoutManager().LIZ(this.a.getMTagWidth(), this.b);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.f.gre.IMGreetCardView$bindTagLayout$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
