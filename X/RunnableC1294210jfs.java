package X;

import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1294210jfs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;

    public RunnableC1294210jfs(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            FollowColdStartOptManager followColdStartOptManager = FollowColdStartOptManager.LIZ;
            String str = this.b;
            synchronized (followColdStartOptManager) {
                FollowColdStartOptManager.LIZIZ(str);
            }
            return;
        }
        FollowColdStartOptManager followColdStartOptManager2 = FollowColdStartOptManager.LIZ;
        String str2 = this.b;
        followColdStartOptManager2.getClass();
        FollowColdStartOptManager.LIZIZ(str2);
    }
}
