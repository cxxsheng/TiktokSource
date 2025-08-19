package com.bytedance.android.livesdk.feedback.service;

import X.C04WE;
import X.C0ZS5;
import X.C0ZSC;
import X.C0ZW2;
import X.C279640Aqt;
import X.C904010ZRs;
import X.C904080ZRz;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class RoomLightFeedbackConfig implements C04WE {
    public final C0ZW2 LIZ;
    public final C904080ZRz LIZIZ;
    public final DataCenter LIZJ;
    public final Lazy LIZLLL;
    public final CompositeDisposable LJ;

    @Override // X.C04WE
    public FeedbackCard LIZLLL(long j) {
        throw null;
    }

    @Override // X.C04WE
    public final void onLeaveRoom() {
        this.LJ.clear();
    }

    @Override // X.C04WE
    public C0ZS5 LJ() {
        return (BaseFeedbackConditionObserver) this.LIZLLL.getValue();
    }

    @Override // X.C04WE
    public final void LIZ() {
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "RoomLightFeedbackConfig";
        monitor.LIZJ("invoke onShowFeedback");
        monitor.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
        monitor.LIZLLL();
        C0ZSC c0zscLIZ = C279640Aqt.LIZ();
        if (c0zscLIZ != null) {
            c0zscLIZ.tj(this.LIZIZ.LIZ, new ALambdaS906S0100000_22(this, 221));
        }
    }

    @Override // X.C04WE
    public final void LIZIZ() {
        Room room;
        FeedbackCard feedbackCard;
        DataCenter dataCenter = this.LIZJ;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (feedbackCard = room.mFeedbackCard) != null) {
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "RoomLightFeedbackConfig";
            monitor.LIZJ("onStartRoom，保存进房问卷数据");
            monitor.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
            monitor.LIZLLL();
            C0ZSC c0zscLIZ = C279640Aqt.LIZ();
            if (c0zscLIZ != null) {
                c0zscLIZ.Zk1(this.LIZIZ.LIZ, feedbackCard);
            }
        }
        if (LIZLLL(this.LIZIZ.LIZ) != null) {
            BaseFeedbackConditionObserver baseFeedbackConditionObserver = (BaseFeedbackConditionObserver) this.LIZLLL.getValue();
            if (baseFeedbackConditionObserver != null) {
                baseFeedbackConditionObserver.startFeedbackObserve();
                return;
            }
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Oow
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            FeedbackMonitor.Monitor monitor2 = new FeedbackMonitor.Monitor();
            monitor2.LIZ = "RoomLightFeedbackConfig";
            monitor2.LIZJ("onStartRoom，没有问卷数据，监听服务端消息下发问卷, 主看播都生效");
            monitor2.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
            monitor2.LIZLLL();
            C904010ZRs c904010ZRs = new C904010ZRs(this.LIZJ);
            c904010ZRs.b = new ALambdaS959S0100000_22(this, 19);
            c904010ZRs.startObserve();
            return;
        }
        if (!this.LIZIZ.LIZJ) {
            return;
        }
        FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
        monitor3.LIZ = "RoomLightFeedbackConfig";
        monitor3.LIZJ("onStartRoom，没有问卷数据，监听服务端消息下发问卷， 仅主播侧生效");
        monitor3.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
        monitor3.LIZLLL();
        C904010ZRs c904010ZRs2 = new C904010ZRs(this.LIZJ);
        c904010ZRs2.b = new ALambdaS959S0100000_22(this, 19);
        c904010ZRs2.startObserve();
    }

    @Override // X.C04WE
    public final void LIZJ(FeedbackHideCode code) {
        String strName;
        C0ZSC c0zscLIZ;
        FeedItem feedItemZU0;
        Room room;
        FeedbackCard feedbackCard;
        Intrinsics.checkNotNullParameter(code, "code");
        C0ZSC c0zscLIZ2 = C279640Aqt.LIZ();
        FeedbackCard.FeedbackStatus status = null;
        if (c0zscLIZ2 != null && (feedItemZU0 = c0zscLIZ2.zU0(this.LIZIZ.LIZ)) != null && (room = feedItemZU0.getRoom()) != null && (feedbackCard = room.mFeedbackCard) != null) {
            status = feedbackCard.getStatus();
        }
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "RoomLightFeedbackConfig";
        monitor.LIZJ("invoke onHideFeedback");
        monitor.LIZ(Long.valueOf(this.LIZIZ.LIZ), "roomId");
        if (status == null || (strName = status.name()) == null) {
            strName = "unknown";
        }
        monitor.LIZ(strName, "status");
        monitor.LIZLLL();
        if ((status == FeedbackCard.FeedbackStatus.DEFAULT || status == FeedbackCard.FeedbackStatus.COMPLETE) && (c0zscLIZ = C279640Aqt.LIZ()) != null) {
            c0zscLIZ.iQ0(this.LIZIZ.LIZ, new ALambdaS245S0300000_22(this, status, code, 20));
        }
    }

    public RoomLightFeedbackConfig(C0ZW2 lightContext, C904080ZRz feedbackSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(lightContext, "lightContext");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
        this.LIZ = lightContext;
        this.LIZIZ = feedbackSession;
        this.LIZJ = dataCenter;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 380));
        this.LJ = new CompositeDisposable();
    }
}
