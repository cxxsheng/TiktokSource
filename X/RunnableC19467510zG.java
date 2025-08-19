package X;

import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.10zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19467510zG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SelfFollowingRelationFragment a;
    public final /* synthetic */ String b;

    public RunnableC19467510zG(SelfFollowingRelationFragment selfFollowingRelationFragment, String str) {
        this.a = selfFollowingRelationFragment;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<T> list;
        int iWW = this.a.wW(this.b);
        if (iWW >= 0 && (list = this.a.SV().mItems) != 0 && iWW < list.size()) {
            this.a.SV().notifyItemChanged(iWW);
        }
    }
}
