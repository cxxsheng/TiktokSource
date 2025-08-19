package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotCons;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Xgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC859360Xgh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HotSearchCommentListFragment a;

    public RunnableC859360Xgh(HotSearchCommentListFragment hotSearchCommentListFragment) {
        this.a = hotSearchCommentListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String sentenceId;
        HotSearchCommentParam hotSearchCommentParam;
        Keva kevaLIZIZ = HotSpotCons.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hotspot_search_publish_comments_");
        C859370Xgi c859370Xgi = this.a.f;
        if (c859370Xgi != null && (hotSearchCommentParam = c859370Xgi.c) != null) {
            sentenceId = hotSearchCommentParam.getSentenceId();
        } else {
            sentenceId = null;
        }
        sb.append(sentenceId);
        kevaLIZIZ.erase(StringBuilderCache.release(sb));
        C859370Xgi c859370Xgi2 = this.a.f;
        if (c859370Xgi2 != null) {
            c859370Xgi2.i = 0;
        }
    }
}
