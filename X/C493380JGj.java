package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.minigame.merge.miniapp.monitor.MiniAppPerformanceDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;

/* renamed from: X.0JGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C493380JGj implements PerfMonitorListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ MiniAppPerformanceDialog b;

    public C493380JGj(MiniAppPerformanceDialog miniAppPerformanceDialog, Context context) {
        this.b = miniAppPerformanceDialog;
        this.a = context;
    }

    @Override // com.tt.miniapp.monitor.performance.PerfMonitorListener
    public final void onPerformanceMonitor(final PerformanceEntity performanceEntity, String str) {
        BdpPool.runOnMain(new Runnable() { // from class: X.0JGk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C493380JGj c493380JGj = this.b;
                c493380JGj.b.updatePerformanceInfo(c493380JGj.a, performanceEntity);
            }
        });
    }
}
