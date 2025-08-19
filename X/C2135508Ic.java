package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2135508Ic {
    public static final void LIZ(InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        IFeedViewHolder currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
        if (currentViewHolderP == null) {
            return;
        }
        if (currentViewHolderP.getAwemeType() != 101) {
            FeedItemFragmentVM feedVM = currentViewHolderP.getFeedVM();
            if (feedVM != null && (qLiveData = feedVM.j5) != null) {
                qLiveData.setValue(str);
                return;
            }
            return;
        }
        Context contextP = interfaceC1659530tB6.getContextP();
        if (contextP == null) {
            return;
        }
        EventBusWrapper.post(new C1351460lAD(1, 0.0f, contextP.hashCode(), 0.0f, 3, true));
    }
}
