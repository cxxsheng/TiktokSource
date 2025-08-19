package X;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.episode.TeenEpisodeBottomDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kNE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1321090kNE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TeenEpisodeBottomDialogFragment a;

    public RunnableC1321090kNE(TeenEpisodeBottomDialogFragment teenEpisodeBottomDialogFragment) {
        this.a = teenEpisodeBottomDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.a.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishLoadMore();
        }
    }
}
