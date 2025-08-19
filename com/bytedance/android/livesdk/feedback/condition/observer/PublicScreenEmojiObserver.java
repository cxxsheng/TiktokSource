package com.bytedance.android.livesdk.feedback.condition.observer;

import X.C0ZS4;
import X.C904080ZRz;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.livesdk.feedback.condition.trigger.BottomRightCardShowTrigger;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver;
import com.bytedance.android.livesdk.feedback.service.RoomPublicScreenEmojiFeedbackConfig;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PublicScreenEmojiObserver extends FeedbackCommonObserver {
    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver
    public final void LIZJ() {
        C0ZS4<Object> c0zs4FindTriggerById = findTriggerById(TriggerId.BOTTOM_RIGHT_CARD_SHOW);
        if (c0zs4FindTriggerById != null) {
            c0zs4FindTriggerById.startObserve();
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver
    public final List<C0ZS4<Object>> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.LIZLLL());
        BottomRightCardShowTrigger bottomRightCardShowTrigger = new BottomRightCardShowTrigger(getDataCenter());
        bindThisHandleAction(bottomRightCardShowTrigger, new ALambdaS906S0100000_22(this, 194));
        arrayList.add(bottomRightCardShowTrigger);
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver
    public final void LJFF() {
        BottomRightCardShowTrigger bottomRightCardShowTrigger;
        C0ZS4<Object> c0zs4FindTriggerById = findTriggerById(TriggerId.BOTTOM_RIGHT_CARD_SHOW);
        if ((c0zs4FindTriggerById instanceof BottomRightCardShowTrigger) && (bottomRightCardShowTrigger = (BottomRightCardShowTrigger) c0zs4FindTriggerById) != null && !bottomRightCardShowTrigger.LJI()) {
            getConfig().LIZ();
        } else {
            LJI("the right bottom card is showing");
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver, com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver, X.C0ZS5
    public final void startFeedbackObserve() {
        FeedbackCard.FeedbackStatus status;
        FeedbackCard feedbackCardLIZLLL = getConfig().LIZLLL(getFeedbackSession().LIZ);
        if (feedbackCardLIZLLL != null) {
            status = feedbackCardLIZLLL.getStatus();
        } else {
            status = null;
        }
        if (status == FeedbackCard.FeedbackStatus.COMPLETE) {
            LJI("startFeedbackObserve fail.the emoji feedback is complete");
        } else {
            super.startFeedbackObserve();
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver
    public final boolean LIZ(FeedbackCard feedbackCard) {
        BottomRightCardShowTrigger bottomRightCardShowTrigger;
        Intrinsics.checkNotNullParameter(feedbackCard, "feedbackCard");
        if (feedbackCard.canShowDirectly()) {
            C0ZS4<Object> c0zs4FindTriggerById = findTriggerById(TriggerId.BOTTOM_RIGHT_CARD_SHOW);
            if ((c0zs4FindTriggerById instanceof BottomRightCardShowTrigger) && (bottomRightCardShowTrigger = (BottomRightCardShowTrigger) c0zs4FindTriggerById) != null && !bottomRightCardShowTrigger.LJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJI(String msg) {
        Object obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "RoomBottomRightCardConditionObserver";
        monitor.LIZJ(msg);
        monitor.LIZ(Long.valueOf(getFeedbackSession().LIZ), "roomId");
        FeedbackCard feedbackCard = getFeedbackCard();
        if (feedbackCard == null || (obj = feedbackCard.feedbackType) == null) {
            obj = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        monitor.LIZ(obj, "feedback_type");
        monitor.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicScreenEmojiObserver(RoomPublicScreenEmojiFeedbackConfig config, C904080ZRz feedbackSession, DataCenter dataCenter) {
        super(config, feedbackSession, dataCenter);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
    }
}
