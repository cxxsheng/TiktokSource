package com.bytedance.android.livesdk.feedback.condition.observer;

import X.AbstractC902740ZMv;
import X.C04WE;
import X.C0ZS4;
import X.C0ZS5;
import X.C0ZS6;
import X.C904000ZRr;
import X.C904080ZRz;
import X.C948740agf;
import com.bytedance.android.live.base.model.feedback.Condition;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feedback.condition.trigger.ReportTrigger;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.message.model.FeedbackActionMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class BaseFeedbackConditionObserver implements C0ZS5 {
    public static final C0ZS6 Companion = new Object() { // from class: X.0ZS6
    };
    public final C04WE config;
    public final DataCenter dataCenter;
    public FeedbackCard feedbackCard;
    public final C904080ZRz feedbackSession;
    public final List<C0ZS4<Object>> triggerActions;

    public abstract void handleFeedbackActionMsg(FeedbackActionMessage feedbackActionMessage);

    public abstract void onReport();

    @Override // X.C0ZS5
    public abstract /* synthetic */ void reset();

    @Override // X.C0ZS5
    public abstract /* synthetic */ void startFeedbackObserve();

    public final C04WE getConfig() {
        return this.config;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final FeedbackCard getFeedbackCard() {
        return this.feedbackCard;
    }

    public final C904080ZRz getFeedbackSession() {
        return this.feedbackSession;
    }

    public final List<C0ZS4<Object>> getTriggerActions() {
        return this.triggerActions;
    }

    public void onLiveEnd() {
        Object obj;
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "BaseFeedbackConditionObserver";
        monitor.LIZJ("onLiveEnd");
        monitor.LIZ(Long.valueOf(this.feedbackSession.LIZ), "roomId");
        FeedbackCard feedbackCard = this.feedbackCard;
        if (feedbackCard == null || (obj = feedbackCard.feedbackType) == null) {
            obj = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        monitor.LIZ(obj, "feedback_type");
        monitor.LIZLLL();
        FeedbackCard feedbackCard2 = this.feedbackCard;
        if (feedbackCard2 != null) {
            feedbackCard2.updateFeedbackStatus(FeedbackCard.FeedbackStatus.COMPLETE);
        }
        C0ZS4<Object> c0zs4FindTriggerById = findTriggerById(TriggerId.TOTAL_WATCH_TIME_SECTION);
        if (c0zs4FindTriggerById != null) {
            c0zs4FindTriggerById.reset();
        }
        this.config.LIZJ(FeedbackHideCode.LIVE_END);
        reset();
    }

    public List<C0ZS4<Object>> getCommonTriggers() {
        C904000ZRr c904000ZRr = new C904000ZRr(this.dataCenter);
        bindThisHandleAction(c904000ZRr, new ALambdaS906S0100000_22(this, BuildConfig.VERSION_CODE));
        ReportTrigger reportTrigger = new ReportTrigger();
        bindThisHandleAction(reportTrigger, new ALambdaS906S0100000_22(this, 191));
        final DataCenter dataCenter = this.dataCenter;
        AbstractC902740ZMv abstractC902740ZMv = new AbstractC902740ZMv(dataCenter) { // from class: X.0ZRt
            public final List<Integer> e = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(MessageType.FEEDBACK_ACTION_MESSAGE.getIntType()));
            public final TriggerId f = TriggerId.RECEIVE_FEEDBACK_MSG;

            @Override // X.AbstractC902740ZMv
            public final List<Integer> LJII() {
                return this.e;
            }

            @Override // X.C0ZS4
            public final TriggerId getId() {
                return this.f;
            }

            @Override // X.AbstractC902740ZMv
            public final void LJIIIIZZ(IMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg instanceof FeedbackActionMessage) {
                    LIZJ("on action：receive feedback msg", new Pair[0]);
                    ALogger.d("BaseFeedbackTrigger", "on action：receive feedback msg");
                    LJ(msg);
                }
            }
        };
        bindThisHandleMsg(abstractC902740ZMv);
        List<C0ZS4<Object>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c904000ZRr, reportTrigger, abstractC902740ZMv);
        shouldAddTrigger(listMutableListOf, 5L, new ALambdaS853S0100000_22(this, 372));
        shouldAddTrigger(listMutableListOf, 1L, new ALambdaS853S0100000_22(this, 373));
        shouldAddTrigger(listMutableListOf, 2L, new ALambdaS853S0100000_22(this, 374));
        shouldAddTrigger(listMutableListOf, 4L, new ALambdaS853S0100000_22(this, 375));
        shouldAddTrigger(listMutableListOf, 6L, new ALambdaS853S0100000_22(this, 376));
        shouldAddTrigger(listMutableListOf, 5L, new ALambdaS853S0100000_22(this, 377));
        return listMutableListOf;
    }

    public final void setFeedbackCard(FeedbackCard feedbackCard) {
        this.feedbackCard = feedbackCard;
    }

    public final C0ZS4<Object> bindThisHandleMsg(C0ZS4<FeedbackActionMessage> c0zs4) {
        Intrinsics.checkNotNullParameter(c0zs4, "<this>");
        c0zs4.LIZ(new ALambdaS959S0100000_22(this, 18));
        return c0zs4;
    }

    @Override // X.C0ZS5
    public C0ZS4<Object> findTriggerById(TriggerId triggerId) {
        Object next;
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Iterator<T> it = this.triggerActions.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0ZS4) next).getId() == triggerId) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C0ZS4) next;
    }

    public final synchronized boolean removeTriggerById(TriggerId triggerId) {
        boolean z;
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Iterator<C0ZS4<Object>> it = this.triggerActions.iterator();
        z = false;
        while (it.hasNext()) {
            C0ZS4<Object> next = it.next();
            if (next != null && next.getId() == triggerId) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> C0ZS4<T> bindThisHandleAction(C0ZS4<? extends T> c0zs4, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(c0zs4, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        c0zs4.LIZ(new ALambdaS959S0100000_22(action, (Function1<? super C948740agf, Unit>) 17));
        return c0zs4;
    }

    public BaseFeedbackConditionObserver(C04WE config, C904080ZRz feedbackSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
        this.config = config;
        this.feedbackSession = feedbackSession;
        this.dataCenter = dataCenter;
        this.triggerActions = new ArrayList();
    }

    public final List<C0ZS4<Object>> shouldAddTrigger(List<C0ZS4<Object>> list, Function0<Boolean> predicate, Function0<? extends C0ZS4<? extends Object>> block) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!predicate.invoke().booleanValue()) {
            return null;
        }
        list.add(block.invoke());
        return list;
    }

    public final List<C0ZS4<Object>> shouldAddTrigger(List<C0ZS4<Object>> list, long j, Function0<? extends C0ZS4<? extends Object>> block) {
        Condition condition;
        List<Long> list2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        FeedbackCard feedbackCardLIZLLL = this.config.LIZLLL(this.feedbackSession.LIZ);
        boolean z = false;
        if (feedbackCardLIZLLL != null && (condition = feedbackCardLIZLLL.condition) != null && (list2 = condition.actionIds) != null && list2.contains(Long.valueOf(j))) {
            z = true;
        }
        if (!z) {
            return null;
        }
        list.add(block.invoke());
        return list;
    }
}
