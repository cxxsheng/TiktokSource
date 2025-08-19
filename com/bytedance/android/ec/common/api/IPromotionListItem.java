package com.bytedance.android.ec.common.api;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.common.api.IClickPromotionViewListener;
import com.bytedance.android.ec.common.api.IClosePromotionCardListener;
import com.bytedance.android.ec.common.api.IExplainReplayParamsManager;
import com.bytedance.android.ec.common.api.IFinishPlaybackPageListener;
import com.bytedance.android.ec.common.api.IPromotionListEventAction;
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

/* loaded from: classes7.dex */
public interface IPromotionListItem {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class DefaultImpls {
    }

    View createView(ViewGroup viewGroup, boolean z);

    void doAddCartMotionOpt(Context context, View view, String str, Function0<Unit> function0);

    ECUIPromotion getECUIPromotion();

    int getProductImageSize();

    IExplainReplayParamsManager getReplayParamsManager();

    void onCloseReplayPage(boolean z);

    void onViewRecycled();

    void setClickPromotionViewListener(IClickPromotionViewListener iClickPromotionViewListener);

    void setClosePromotionCardListener(IClosePromotionCardListener iClosePromotionCardListener);

    void setEventAction(IPromotionListEventAction iPromotionListEventAction);

    void setFinishPlaybackPageListener(IFinishPlaybackPageListener iFinishPlaybackPageListener);

    void setItemBtmHandler(IPromotionListItemBtmHandler iPromotionListItemBtmHandler);

    void setLiveArgument(Context context, LiveRoomArgument liveRoomArgument);

    void setShowOptimizeCardStyle(boolean z);

    void showOrHidePromotionItemAnim(boolean z, PlaybackSmallCardViewState playbackSmallCardViewState, Function0<Unit> function0);

    void updateLocalView(UpdateLocalViewType updateLocalViewType, Object obj);

    void updatePromotion(PromotionItem promotionItem, int i, Set<String> set, Set<String> set2, ECEventHistoryMap eCEventHistoryMap);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IPromotionListItem createDefaultImpl() {
            return new IPromotionListItem() { // from class: X.0OIi
                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void doAddCartMotionOpt(Context context, View view, String str, Function0<Unit> callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final ECUIPromotion getECUIPromotion() {
                    return null;
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final int getProductImageSize() {
                    return 0;
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final IExplainReplayParamsManager getReplayParamsManager() {
                    return null;
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void onCloseReplayPage(boolean z) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void onViewRecycled() {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setClickPromotionViewListener(IClickPromotionViewListener iClickPromotionViewListener) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setClosePromotionCardListener(IClosePromotionCardListener iClosePromotionCardListener) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setEventAction(IPromotionListEventAction iPromotionListEventAction) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setFinishPlaybackPageListener(IFinishPlaybackPageListener iFinishPlaybackPageListener) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setItemBtmHandler(IPromotionListItemBtmHandler iPromotionListItemBtmHandler) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setLiveArgument(Context context, LiveRoomArgument argument) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(argument, "argument");
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void setShowOptimizeCardStyle(boolean z) {
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void showOrHidePromotionItemAnim(boolean z, PlaybackSmallCardViewState smallCardViewState, Function0<Unit> function0) {
                    Intrinsics.checkNotNullParameter(smallCardViewState, "smallCardViewState");
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void updateLocalView(UpdateLocalViewType type, Object obj) {
                    Intrinsics.checkNotNullParameter(type, "type");
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final void updatePromotion(PromotionItem item, int i, Set<String> explainEntranceShownIdSet, Set<String> askExplainShownIdSet, ECEventHistoryMap eventMap) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(explainEntranceShownIdSet, "explainEntranceShownIdSet");
                    Intrinsics.checkNotNullParameter(askExplainShownIdSet, "askExplainShownIdSet");
                    Intrinsics.checkNotNullParameter(eventMap, "eventMap");
                }

                @Override // com.bytedance.android.ec.common.api.IPromotionListItem
                public final View createView(ViewGroup parent, boolean z) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new View(parent.getContext());
                }
            };
        }
    }
}
