package Y;

import X.C20038613Lx;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaImpl;
import com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class AContinuationS100S0101000_40 implements Continuation {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object then$1(AContinuationS100S0101000_40 aContinuationS100S0101000_40, Task task) {
        FollowNoticeApiManager.a.LIZIZ((IBDNetworkTagContextProvider) aContinuationS100S0101000_40.l0, aContinuationS100S0101000_40.i1);
        return null;
    }

    public static final Object then$0(AContinuationS100S0101000_40 aContinuationS100S0101000_40, Task task) {
        FeedAdPythiaImpl feedAdPythiaImpl = (FeedAdPythiaImpl) aContinuationS100S0101000_40.l0;
        int i = aContinuationS100S0101000_40.i1;
        C20038613Lx c20038613LxRemove = feedAdPythiaImpl.LIZIZ.remove(Integer.valueOf(i));
        if (c20038613LxRemove != null) {
            feedAdPythiaImpl.LJFF(i, c20038613LxRemove);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS100S0101000_40(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
