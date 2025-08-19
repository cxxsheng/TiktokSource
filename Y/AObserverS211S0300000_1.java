package Y;

import X.AbstractC21647719h2;
import X.C2322608wf;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class AObserverS211S0300000_1 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS211S0300000_1 aObserverS211S0300000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((Ref.BooleanRef) aObserverS211S0300000_1.l0).element && !Intrinsics.areEqual(((AbstractC21647719h2) aObserverS211S0300000_1.l1).getPagerNameByIndex(iIntValue), "page_profile")) {
            ((Function0) aObserverS211S0300000_1.l2).invoke();
            ((Ref.BooleanRef) aObserverS211S0300000_1.l0).element = false;
        }
    }

    public static final void onChanged$1(AObserverS211S0300000_1 aObserverS211S0300000_1, Object aid) {
        String aid2;
        QLiveData<Aweme> qLiveData;
        HashMap<Aweme, Aweme> map;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme awemeLJJJJI = ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.LJJJJI();
        Aweme awemeLIZIZ = null;
        if (awemeLJJJJI != null) {
            aid2 = awemeLJJJJI.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            int currentPosition = ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.mFeedContext.feedDataContext().getCurrentPosition() + 1;
            if (currentPosition < ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.mFeedContext.feedDataContext().getItemCount()) {
                awemeLIZIZ = ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.mFeedContext.feedDataContext().LIZIZ(currentPosition);
            }
            C2322608wf c2322608wfV = ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).V();
            if (c2322608wfV != null && (map = c2322608wfV.b) != null) {
                map.put(((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.LJJJJI(), awemeLIZIZ);
            }
            C2322608wf c2322608wfV2 = ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).V();
            if (c2322608wfV2 != null && (qLiveData = c2322608wfV2.c) != null) {
                qLiveData.postValue(((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.LJJJJI());
            }
            if (((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).videoItemParams.mFeedContext.feedViewPagerContext().moveViewPagerToNext(false)) {
                FeedDislikeRevocablePresenter feedDislikeRevocablePresenter = (FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0;
                feedDislikeRevocablePresenter.videoItemParams.isRevoicableDislike = true;
                feedDislikeRevocablePresenter.a = true;
            } else {
                ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).T(false);
                ((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0).W();
            }
        }
        ((FeedItemFragmentVM) aObserverS211S0300000_1.l1).b.observe((Fragment) aObserverS211S0300000_1.l2, new AObserverS235S0100000_1((FeedDislikeRevocablePresenter) aObserverS211S0300000_1.l0, 8));
    }

    public AObserverS211S0300000_1(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
