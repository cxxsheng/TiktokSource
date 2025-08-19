package X;

import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager.GrouponFeedbackManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0brn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC994080brn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GrouponFeedbackManager a;
    public final /* synthetic */ String b;

    public RunnableC994080brn(GrouponFeedbackManager grouponFeedbackManager, String str) {
        this.a = grouponFeedbackManager;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LJFF.containsKey(this.b)) {
            C994020brh c994020brh = this.a.LJFF.get(this.b);
            this.a.LJFF.remove(this.b);
            if (c994020brh != null) {
                c994020brh.LIZJ = null;
                ViewExtensionsKt.LJIIIZ(c994020brh.LIZIZ);
                c994020brh.LIZIZ.release();
                int size = this.a.LJI.size();
                GrouponFeedbackManager grouponFeedbackManager = this.a;
                if (size < grouponFeedbackManager.LJIIIZ) {
                    grouponFeedbackManager.LJI.add(c994020brh);
                }
            }
        }
    }
}
