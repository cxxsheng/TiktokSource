package com.bytedance.android.livesdk.feedback.service;

import X.C04WE;
import X.C0ZS4;
import X.C0ZS7;
import X.C904080ZRz;
import com.bytedance.android.live.base.model.feedback.Condition;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.condition.trigger.TotalWatchTimeToInsertTrigger;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.message.model.FeedbackActionMessage;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS79S0100100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class FeedbackCommonObserver extends BaseFeedbackConditionObserver {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public void LIZJ() {
    }

    public void LJFF() {
        getConfig().LIZ();
    }

    @Override // com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver
    public final void onReport() {
        LJ("onReport");
        FeedbackCard feedbackCard = getFeedbackCard();
        if (feedbackCard != null) {
            feedbackCard.updateFeedbackStatus(FeedbackCard.FeedbackStatus.COMPLETE);
        }
        getConfig().LIZJ(FeedbackHideCode.REPORT);
        reset();
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check2Show, inDisplayTimeCondition:");
        sb.append(this.LIZ);
        sb.append(" satisfyActionCondition:");
        sb.append(this.LIZIZ);
        sb.append("  satisfyPcuCondition:");
        sb.append(this.LIZJ);
        LJ(StringBuilderCache.release(sb));
        if (this.LIZ && this.LIZIZ && this.LIZJ) {
            LJFF();
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver, X.C0ZS5
    public void reset() {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        Iterator<T> it = getTriggerActions().iterator();
        while (it.hasNext()) {
            ((C0ZS4) it.next()).reset();
        }
        getTriggerActions().clear();
    }

    public List<C0ZS4<Object>> LIZLLL() {
        final long j;
        Long l;
        Condition condition;
        Condition condition2;
        FeedbackCard feedbackCardLIZLLL = getConfig().LIZLLL(getFeedbackSession().LIZ);
        if (feedbackCardLIZLLL != null && (condition2 = feedbackCardLIZLLL.condition) != null) {
            j = condition2.pcuLowerThreshold;
        } else {
            j = 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getCommonTriggers());
        shouldAddTrigger(arrayList, new Function0<Boolean>() { // from class: com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver$getTriggers$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, new ALambdaS79S0100100_22(this, j, 0));
        long j2 = getFeedbackSession().LIZ;
        boolean z = getFeedbackSession().LIZJ;
        Long l2 = null;
        if (feedbackCardLIZLLL != null && (condition = feedbackCardLIZLLL.condition) != null) {
            l = condition.fromTime;
        } else {
            l = null;
            if (feedbackCardLIZLLL != null) {
            }
            TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger = new TotalWatchTimeToInsertTrigger(j2, z, l, l2);
            bindThisHandleAction(totalWatchTimeToInsertTrigger, new ALambdaS906S0100000_22(this, 217));
            arrayList.addAll(CollectionsKt__CollectionsJVMKt.listOf(totalWatchTimeToInsertTrigger));
            return arrayList;
        }
        Condition condition3 = feedbackCardLIZLLL.condition;
        if (condition3 != null) {
            l2 = condition3.toTime;
        }
        TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger2 = new TotalWatchTimeToInsertTrigger(j2, z, l, l2);
        bindThisHandleAction(totalWatchTimeToInsertTrigger2, new ALambdaS906S0100000_22(this, 217));
        arrayList.addAll(CollectionsKt__CollectionsJVMKt.listOf(totalWatchTimeToInsertTrigger2));
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver, X.C0ZS5
    public void startFeedbackObserve() {
        List<Long> list;
        FeedbackCard feedbackCardLIZLLL = getConfig().LIZLLL(getFeedbackSession().LIZ);
        if (C0ZS7.LIZ.getValue().booleanValue()) {
            if (feedbackCardLIZLLL != null) {
                if (feedbackCardLIZLLL.isComplete()) {
                    LJ("startFeedbackObserve fail, the feedback has completed");
                    return;
                }
            } else {
                return;
            }
        } else if (feedbackCardLIZLLL == null) {
            return;
        }
        setFeedbackCard(feedbackCardLIZLLL);
        this.LIZJ = true;
        Iterator<T> it = getTriggerActions().iterator();
        while (it.hasNext()) {
            ((C0ZS4) it.next()).reset();
        }
        getTriggerActions().clear();
        getTriggerActions().addAll(LIZLLL());
        if (LIZ(feedbackCardLIZLLL)) {
            LJ("show directly");
            LJFF();
            C0ZS4<Object> c0zs4FindTriggerById = findTriggerById(TriggerId.REPORT);
            if (c0zs4FindTriggerById != null) {
                c0zs4FindTriggerById.startObserve();
            }
            LIZJ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedback_room ");
        sb.append(feedbackCardLIZLLL);
        ALogger.d("FeedbackCommonObserver", StringBuilderCache.release(sb));
        Condition condition = feedbackCardLIZLLL.condition;
        if (condition == null) {
            LJFF();
            return;
        }
        this.LIZ = false;
        Long l = condition.actionType;
        if ((l != null && l.equals(2L)) || ((list = condition.actionIds) != null && list.isEmpty())) {
            this.LIZIZ = true;
        }
        Iterator<T> it2 = getTriggerActions().iterator();
        while (it2.hasNext()) {
            ((C0ZS4) it2.next()).startObserve();
        }
    }

    public boolean LIZ(FeedbackCard feedbackCard) {
        Intrinsics.checkNotNullParameter(feedbackCard, "feedbackCard");
        return feedbackCard.canShowDirectly();
    }

    public final void LJ(String str) {
        Object obj;
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "FeedbackCommonObserver";
        monitor.LIZJ(str);
        monitor.LIZ(Long.valueOf(getFeedbackSession().LIZ), "roomId");
        FeedbackCard feedbackCard = getFeedbackCard();
        if (feedbackCard == null || (obj = feedbackCard.feedbackType) == null) {
            obj = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        monitor.LIZ(obj, "feedback_type");
        monitor.LIZLLL();
    }

    @Override // com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver
    public final void handleFeedbackActionMsg(FeedbackActionMessage feedbackActionMessage) {
        Condition condition;
        List<Long> list;
        FeedbackCard feedbackCard = getFeedbackCard();
        Long l = null;
        if (feedbackCard != null && (condition = feedbackCard.condition) != null && (list = condition.actionIds) != null) {
            Long l2 = condition.actionType;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage action:");
            if (feedbackActionMessage != null) {
                l = feedbackActionMessage.a;
            }
            sb.append(l);
            ALogger.d("FeedbackCommonObserver", StringBuilderCache.release(sb));
            if (feedbackActionMessage != null && CollectionsKt___CollectionsKt.contains(list, feedbackActionMessage.a) && l2 != null) {
                if (l2.longValue() == 2) {
                    this.LIZIZ = false;
                    LJ("hide by negative action");
                    getConfig().LIZJ(FeedbackHideCode.NEGATIVE_ACTION);
                    reset();
                    return;
                }
                if (l2.longValue() != 1) {
                    return;
                }
                this.LIZIZ = true;
                LJ("checkShow by action");
                LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackCommonObserver(C04WE config, C904080ZRz feedbackSession, DataCenter dataCenter) {
        super(config, feedbackSession, dataCenter);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
        this.LIZJ = true;
    }
}
