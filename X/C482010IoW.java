package X;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;

/* renamed from: X.0IoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482010IoW extends AbstractRunnableC482130Ioi {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ErrorCodeEvent e;
    public final /* synthetic */ LaunchScheduler f;

    @Override // java.lang.Runnable
    public final void run() {
        this.f.stopListenLaunchStatus();
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0Ioe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C482010IoW c482010IoW = this.a;
                c482010IoW.f.mRealView.miniAppDownloadInstallFail(c482010IoW.e);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C482010IoW(LaunchScheduler launchScheduler, ErrorCodeEvent errorCodeEvent) {
        super("pkg_download_failed", "bind_view");
        this.f = launchScheduler;
        this.e = errorCodeEvent;
    }
}
