package X;

import com.ss.android.ugc.aweme.following.recent.RecentUpdateActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19467610zH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecentUpdateActivity a;
    public final /* synthetic */ String b;

    public RunnableC19467610zH(RecentUpdateActivity recentUpdateActivity, String str) {
        this.a = recentUpdateActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iY3 = this.a.Y3(this.b);
        C19457510xe c19457510xe = null;
        if (iY3 >= 0) {
            C19457510xe c19457510xe2 = this.a.c;
            if (c19457510xe2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c19457510xe2 = null;
            }
            List<T> list = c19457510xe2.mItems;
            if (list != 0 && iY3 < list.size()) {
                C19457510xe c19457510xe3 = this.a.c;
                if (c19457510xe3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457510xe = c19457510xe3;
                }
                c19457510xe.notifyItemChanged(iY3);
            }
        }
    }
}
