package X;

import android.view.ViewGroup;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager.GrouponFeedbackManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0bcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984640bcZ extends AbstractC982700bZR implements InterfaceC985870beY {
    public GrouponFeedbackManager j;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        GrouponFeedbackManager grouponFeedbackManager;
        C985910bec c985910bec = this.a.LJIJ;
        if (c985910bec != null) {
            grouponFeedbackManager = new GrouponFeedbackManager(c985910bec);
        } else {
            grouponFeedbackManager = null;
        }
        this.j = grouponFeedbackManager;
        C985910bec c985910bec2 = this.a.LJIJ;
        if (c985910bec2 != null) {
            c985910bec2.LJIIJ = this;
        }
        if (grouponFeedbackManager != null) {
            grouponFeedbackManager.LIZJ();
        }
    }

    @Override // X.InterfaceC985870beY
    public final void LJJ(NearbyC2CardData nearbyC2CardData) {
        GrouponFeedbackManager grouponFeedbackManager = this.j;
        if (grouponFeedbackManager != null) {
            grouponFeedbackManager.LIZIZ(nearbyC2CardData);
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJIJLIJ(boolean z) {
        GrouponFeedbackManager grouponFeedbackManager = this.j;
        if (grouponFeedbackManager != null) {
            GrouponFeedbackManager.LIZ(grouponFeedbackManager);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C984640bcZ(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        GrouponFeedbackManager grouponFeedbackManager;
        C976610bPc feedConfig;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isLoadMore() && (grouponFeedbackManager = this.j) != null && (feedConfig = data.getFeedConfig()) != null) {
            grouponFeedbackManager.LJIIJ = feedConfig;
        }
    }

    @Override // X.InterfaceC985870beY
    public final boolean LJJJZ(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        GrouponFeedbackManager grouponFeedbackManager = this.j;
        if (grouponFeedbackManager != null) {
            return grouponFeedbackManager.LJ.containsKey(cardId);
        }
        return false;
    }

    @Override // X.InterfaceC985870beY
    public final void LJJIIJ(NearbyC2CardData nearbyC2CardData, ViewGroup itemView, boolean z, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GrouponFeedbackManager grouponFeedbackManager = this.j;
        if (grouponFeedbackManager != null) {
            grouponFeedbackManager.LIZLLL(nearbyC2CardData, itemView, z, i);
        }
    }
}
