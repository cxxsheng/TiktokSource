package X;

import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pile.clientcount.ClientOcrPileAB;
import kotlin.Pair;

/* renamed from: X.1FMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309831FMs extends C1FNB {
    @Override // X.C1FNG
    public final void LIZ() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Pair<Boolean, Integer>> qLiveData;
        C20280314Gw c20280314Gw = this.LIZ;
        if (c20280314Gw != null && (feedItemFragmentVM = c20280314Gw.LIZIZ) != null && (qLiveData = feedItemFragmentVM.x6) != null) {
            qLiveData.setValue(new Pair<>(Boolean.TRUE, Integer.valueOf(ClientOcrPileAB.LIZ().getFoldMaxLine())));
        }
    }
}
