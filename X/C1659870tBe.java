package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* renamed from: X.0tBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659870tBe implements InterfaceC1659860tBd, InterfaceC1670850tTM {
    public final /* synthetic */ InterfaceC1659530tB6 LIZ;

    @Override // X.InterfaceC1659860tBd
    public final boolean canMoveToNext() {
        Boolean value;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        IFeedViewHolder currentViewHolderP = this.LIZ.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.u4) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        return !C098S.LIZIZ(value);
    }

    public C1659870tBe(InterfaceC1659530tB6 interfaceC1659530tB6) {
        this.LIZ = interfaceC1659530tB6;
    }
}
