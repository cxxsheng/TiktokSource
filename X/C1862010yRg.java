package X;

import Y.ACallableS423S0100000_36;
import bolts.Task;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;

/* renamed from: X.0yRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1862010yRg implements InterfaceC1715060ucf {
    public final /* synthetic */ C1861990yRe a;

    @Override // X.InterfaceC1715060ucf
    public final void updatePartly(Object obj, int i) {
    }

    public C1862010yRg(C1861990yRe c1861990yRe) {
        this.a = c1861990yRe;
    }

    @Override // X.InterfaceC1715060ucf
    public final void updateData(int i) {
        UnreadLoadMetrics unreadLoadMetrics = this.a.LJIIJ;
        if (unreadLoadMetrics != null) {
            unreadLoadMetrics.LIZIZ("unread_count_refresh");
        }
        HashMap map = new HashMap();
        Task task = this.a.LJII;
        if (task != null) {
            map.put("mUnreadTask", task.toString());
            map.put("canceled", Boolean.valueOf(this.a.LJII.isCancelled()));
            map.put("isCompleted", Boolean.valueOf(this.a.LJII.isCompleted()));
            map.put("isFaulted", Boolean.valueOf(this.a.LJII.isFaulted()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread());
        sb.append("");
        map.put("thread", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        map.put("from", StringBuilderCache.release(sb2));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_updateData", map);
        Task task2 = this.a.LJII;
        if (task2 != null && !task2.isCancelled() && !this.a.LJII.isCompleted() && !this.a.LJII.isFaulted()) {
            this.a.LJIIIIZZ = true;
        } else {
            this.a.LJII = ImTask.callInBackground("IMSessionUnreadManager_updateData", new ACallableS423S0100000_36(this, 11));
        }
    }
}
