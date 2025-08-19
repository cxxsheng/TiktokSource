package X;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;

/* renamed from: X.0IoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C481930IoO extends AbstractRunnableC482130Ioi {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ErrorCodeEvent e;
    public final /* synthetic */ LaunchScheduler f;

    @Override // java.lang.Runnable
    public final void run() {
        this.f.stopListenLaunchStatus();
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0IoZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481930IoO c481930IoO = this.a;
                c481930IoO.f.mRealView.notOnline(c481930IoO.e);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C481930IoO(LaunchScheduler launchScheduler, ErrorCodeEvent errorCodeEvent) {
        super("meta_expired", "bind_view");
        this.f = launchScheduler;
        this.e = errorCodeEvent;
    }
}
