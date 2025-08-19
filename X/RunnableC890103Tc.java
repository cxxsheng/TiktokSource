package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC890103Tc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List<Aweme> a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Aweme c;

    public RunnableC890103Tc(Aweme aweme, String str, List list) {
        this.a = list;
        this.b = str;
        this.c = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        List<Aweme> list = this.a;
        FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
        String str = this.b;
        feedUnreadIndexHolder.getClass();
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, FeedUnreadIndexHolder.LIZLLL(str) - 1);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.c;
        if (aid != null && aid.length() != 0) {
            Intrinsics.checkNotNull(aid);
            aweme2.putOtherParams("latest_group_id", aid);
        }
    }
}
