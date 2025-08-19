package X;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;

/* renamed from: X.0IoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C481990IoU extends AbstractRunnableC482130Ioi {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ErrorCodeEvent e;
    public final /* synthetic */ MetaInfo f;
    public final /* synthetic */ LaunchScheduler g;

    @Override // java.lang.Runnable
    public final void run() {
        this.g.stopListenLaunchStatus();
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0IoV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481990IoU c481990IoU = this.a;
                c481990IoU.g.mRealView.offline(c481990IoU.e, c481990IoU.f);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C481990IoU(LaunchScheduler launchScheduler, ErrorCodeEvent errorCodeEvent, MetaInfo metaInfo) {
        super(BuiltinFetcher.BUILTIN_DIR, "bind_view");
        this.g = launchScheduler;
        this.e = errorCodeEvent;
        this.f = metaInfo;
    }
}
