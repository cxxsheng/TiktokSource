package X;

import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19470210zh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UnreadRecentUpdateActivity a;
    public final /* synthetic */ String b;

    public RunnableC19470210zh(UnreadRecentUpdateActivity unreadRecentUpdateActivity, String str) {
        this.a = unreadRecentUpdateActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iZ3 = this.a.Z3(this.b);
        C19457610xf c19457610xf = null;
        if (iZ3 >= 0) {
            C19457610xf c19457610xf2 = this.a.d;
            if (c19457610xf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c19457610xf2 = null;
            }
            List<T> list = c19457610xf2.mItems;
            if (list != 0 && iZ3 < list.size()) {
                C19457610xf c19457610xf3 = this.a.d;
                if (c19457610xf3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457610xf = c19457610xf3;
                }
                c19457610xf.notifyItemChanged(iZ3);
            }
        }
    }
}
