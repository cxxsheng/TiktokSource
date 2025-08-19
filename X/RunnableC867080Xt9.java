package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Xt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC867080Xt9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchBaseVideoStaggerViewHolder a;

    public RunnableC867080Xt9(SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder) {
        this.a = searchBaseVideoStaggerViewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder = this.a;
        View viewInflate = null;
        if (searchBaseVideoStaggerViewHolder.v == null) {
            ViewStub viewStub = searchBaseVideoStaggerViewHolder.u;
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d11a2);
            }
            SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder2 = this.a;
            ViewStub viewStub2 = searchBaseVideoStaggerViewHolder2.u;
            if (viewStub2 != null && viewStub2.getParent() != null) {
                ViewStub viewStub3 = this.a.u;
                if (viewStub3 != null) {
                    viewInflate = viewStub3.inflate();
                }
                searchBaseVideoStaggerViewHolder2.v = viewInflate;
            } else {
                return;
            }
        }
        View view = this.a.v;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ofj)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }
}
