package X;

import Y.ACallableS415S0100000_28;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.challenge.model.LiveChallengeRecommendResponse;
import java.util.List;

/* renamed from: X.0kew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332070kew extends AbstractC1023460cdB<LiveChallenge, LiveChallengeRecommendResponse> {
    public final ChallengeSelectParams a;

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<LiveChallenge> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((LiveChallengeRecommendResponse) t2).LIZ();
    }

    public C1332070kew(ChallengeSelectParams challengeSelectParams) {
        this.a = challengeSelectParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        if (this.mListQueryType == 1) {
            this.mData = obj;
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS415S0100000_28(this, 0), 0);
    }
}
