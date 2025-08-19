package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.common.api.IClickPromotionViewListener;
import com.bytedance.android.ec.common.api.IClosePromotionCardListener;
import com.bytedance.android.ec.common.api.IExplainReplayParamsManager;
import com.bytedance.android.ec.common.api.IFinishPlaybackPageListener;
import com.bytedance.android.ec.common.api.IPromotionListEventAction;
import com.bytedance.android.ec.common.api.IPromotionListItem;
import com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler;
import com.bytedance.android.ec.common.api.PromotionItem;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.common.api.model.PlaybackSmallCardViewState;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.LiveRoomArgument;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621300OIj extends RecyclerView.ViewHolder implements IPromotionListItem {
    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final View createView(ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void doAddCartMotionOpt(Context context, View view, String str, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final ECUIPromotion getECUIPromotion() {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final int getProductImageSize() {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final IExplainReplayParamsManager getReplayParamsManager() {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void onCloseReplayPage(boolean z) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void onViewRecycled() {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setClickPromotionViewListener(IClickPromotionViewListener iClickPromotionViewListener) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setClosePromotionCardListener(IClosePromotionCardListener iClosePromotionCardListener) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setEventAction(IPromotionListEventAction iPromotionListEventAction) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setFinishPlaybackPageListener(IFinishPlaybackPageListener iFinishPlaybackPageListener) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setItemBtmHandler(IPromotionListItemBtmHandler iPromotionListItemBtmHandler) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setLiveArgument(Context context, LiveRoomArgument argument) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void setShowOptimizeCardStyle(boolean z) {
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void showOrHidePromotionItemAnim(boolean z, PlaybackSmallCardViewState smallCardViewState, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(smallCardViewState, "smallCardViewState");
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void updateLocalView(UpdateLocalViewType type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw null;
    }

    @Override // com.bytedance.android.ec.common.api.IPromotionListItem
    public final void updatePromotion(PromotionItem item, int i, Set<String> explainEntranceShownIdSet, Set<String> askExplainShownIdSet, ECEventHistoryMap eventMap) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(explainEntranceShownIdSet, "explainEntranceShownIdSet");
        Intrinsics.checkNotNullParameter(askExplainShownIdSet, "askExplainShownIdSet");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        throw null;
    }
}
