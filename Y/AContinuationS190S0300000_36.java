package Y;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.feedguide.displayer.GroupFeedImShareGuideDisplay;
import com.ss.android.ugc.aweme.im.feedguide.displayer.RemoteFeedImShareGuideDisplayV2;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class AContinuationS190S0300000_36 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS190S0300000_36 aContinuationS190S0300000_36, Task task) {
        ((GroupFeedImShareGuideDisplay) aContinuationS190S0300000_36.l0).LIZLLL((FeedImShareGuidePresenterV2) aContinuationS190S0300000_36.l1, (CopyOnWriteArrayList) ((Ref.ObjectRef) aContinuationS190S0300000_36.l2).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS190S0300000_36 aContinuationS190S0300000_36, Task task) {
        ((RemoteFeedImShareGuideDisplayV2) aContinuationS190S0300000_36.l0).LIZLLL((FeedImShareGuidePresenterV2) aContinuationS190S0300000_36.l1, (CopyOnWriteArrayList) ((Ref.ObjectRef) aContinuationS190S0300000_36.l2).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS190S0300000_36(Object obj, GroupFeedImShareGuideDisplay groupFeedImShareGuideDisplay, FeedImShareGuidePresenterV2 feedImShareGuidePresenterV2, Ref.ObjectRef<CopyOnWriteArrayList<FastShareTarget>> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = groupFeedImShareGuideDisplay;
        this.l2 = feedImShareGuidePresenterV2;
    }
}
