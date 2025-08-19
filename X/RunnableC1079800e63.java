package X;

import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0e63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1079800e63 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FriendFeedImInteractionPresenter a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C1079790e62 c;

    public RunnableC1079800e63(FriendFeedImInteractionPresenter friendFeedImInteractionPresenter, boolean z, C1079790e62 c1079790e62) {
        this.a = friendFeedImInteractionPresenter;
        this.b = z;
        this.c = c1079790e62;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1655810t56 c1655810t56;
        QLiveData<Pair<Integer, CommentEmoji>> qLiveData;
        this.a.Y();
        if (this.b && (c1655810t56 = this.a.g) != null && (qLiveData = c1655810t56.j) != null) {
            qLiveData.setValue(TuplesKt.to(Integer.valueOf(this.c.LIZLLL), this.c.LIZJ));
        }
        C1079790e62 c1079790e62 = this.c;
        c1079790e62.LIZJ = null;
        c1079790e62.LIZLLL = 0;
    }
}
