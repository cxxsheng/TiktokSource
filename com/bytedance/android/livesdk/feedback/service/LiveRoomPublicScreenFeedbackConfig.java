package com.bytedance.android.livesdk.feedback.service;

import X.C04WE;
import X.C04YG;
import X.C0ZS5;
import X.C0ZS7;
import X.C0ZSC;
import X.C0ZW2;
import X.C279640Aqt;
import X.C904080ZRz;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveRoomPublicScreenFeedbackConfig implements C04WE {
    public final C0ZW2 LIZ;
    public final C904080ZRz LIZIZ;
    public final DataCenter LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C04WE
    public final void onLeaveRoom() {
    }

    @Override // X.C04WE
    public final C0ZS5 LJ() {
        return (BaseFeedbackConditionObserver) this.LIZLLL.getValue();
    }

    @Override // X.C04WE
    public final void LIZIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        FeedbackCard feedbackCard;
        C0ZSC c0zscLIZ;
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZIZ.LIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null && (room = roomContextLIZ.getRoom()) != null && (value = room.getValue()) != null && (feedbackCard = value.mFeedbackCard) != null && (c0zscLIZ = C279640Aqt.LIZ()) != null) {
            c0zscLIZ.Zk1(this.LIZIZ.LIZ, feedbackCard);
        }
        ((BaseFeedbackConditionObserver) this.LIZLLL.getValue()).startFeedbackObserve();
    }

    @Override // X.C04WE
    public final void LIZ() {
        C0ZSC c0zscLIZ = C279640Aqt.LIZ();
        if (c0zscLIZ != null) {
            long j = this.LIZIZ.LIZ;
            ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 220);
            Object obj = ((LinkedHashMap) c0zscLIZ.g).get(Long.valueOf(j));
            if (obj != null) {
                FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
                monitor.LIZ = "LightFeedbackDataManager";
                monitor.LIZJ("insertLiveRoomFeedback");
                monitor.LIZ(Long.valueOf(j), "roomId");
                String jSONString = JsonUtil.toJSONString(obj);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                monitor.LIZ(jSONString, "feedback");
                monitor.LIZLLL();
                aLambdaS906S0100000_22.invoke(obj);
            }
        }
    }

    @Override // X.C04WE
    public final FeedbackCard LIZLLL(long j) {
        FeedbackCard feedbackCardBl1;
        Integer num;
        C0ZSC c0zscLIZ = C279640Aqt.LIZ();
        if (c0zscLIZ == null || (feedbackCardBl1 = c0zscLIZ.bl1(j)) == null || (num = feedbackCardBl1.feedbackType) == null || num.intValue() != 6) {
            return null;
        }
        return feedbackCardBl1;
    }

    @Override // X.C04WE
    public final void LIZJ(FeedbackHideCode code) {
        String strName;
        C0ZSC c0zscLIZ;
        FeedbackCard feedbackCardBl1;
        Intrinsics.checkNotNullParameter(code, "code");
        C0ZSC c0zscLIZ2 = C279640Aqt.LIZ();
        FeedbackCard.FeedbackStatus status = null;
        if (c0zscLIZ2 != null && (feedbackCardBl1 = c0zscLIZ2.bl1(this.LIZIZ.LIZ)) != null) {
            status = feedbackCardBl1.getStatus();
        }
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "LiveRoomPublicScreenFeedbackConfig";
        monitor.LIZJ("invoke onHideFeedback");
        monitor.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
        if (status == null || (strName = status.name()) == null) {
            strName = "unknown";
        }
        monitor.LIZ(strName, "status");
        monitor.LIZLLL();
        if ((status == FeedbackCard.FeedbackStatus.DEFAULT || status == FeedbackCard.FeedbackStatus.COMPLETE) && (c0zscLIZ = C279640Aqt.LIZ()) != null) {
            long j = this.LIZIZ.LIZ;
            ALambdaS245S0300000_22 aLambdaS245S0300000_22 = new ALambdaS245S0300000_22(this, status, code, 18);
            FeedbackCard feedbackCardRemove = c0zscLIZ.g.remove(Long.valueOf(j));
            if (feedbackCardRemove != null) {
                if (C0ZS7.LIZ.getValue().booleanValue()) {
                    c0zscLIZ.b.remove(Long.valueOf(j));
                }
                aLambdaS245S0300000_22.invoke(feedbackCardRemove);
            }
        }
    }

    public LiveRoomPublicScreenFeedbackConfig(C0ZW2 lightContext, C904080ZRz feedbackSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(lightContext, "lightContext");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
        this.LIZ = lightContext;
        this.LIZIZ = feedbackSession;
        this.LIZJ = dataCenter;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 379));
    }
}
