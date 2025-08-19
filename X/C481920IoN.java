package X;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;

/* renamed from: X.0IoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C481920IoN extends AbstractRunnableC482130Ioi {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ErrorCodeEvent e;
    public final /* synthetic */ LaunchScheduler f;

    @Override // java.lang.Runnable
    public final void run() {
        this.f.stopListenLaunchStatus();
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0IoY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481920IoN c481920IoN = this.a;
                c481920IoN.f.mRealView.metaExpired(c481920IoN.e);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C481920IoN(LaunchScheduler launchScheduler, ErrorCodeEvent errorCodeEvent) {
        super("meta_expired", "bind_view");
        this.f = launchScheduler;
        this.e = errorCodeEvent;
    }
}
