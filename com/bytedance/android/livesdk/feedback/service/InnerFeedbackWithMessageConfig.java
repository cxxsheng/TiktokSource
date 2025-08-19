package com.bytedance.android.livesdk.feedback.service;

import X.C04WC;
import X.C04WE;
import X.C0ZS5;
import X.C277160Amt;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InnerFeedbackWithMessageConfig implements C04WE {
    public final RoomSession LIZ;
    public final DataCenter LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C04WE
    public final void LIZIZ() {
    }

    @Override // X.C04WE
    public final void onLeaveRoom() {
    }

    @Override // X.C04WE
    public final C0ZS5 LJ() {
        return (BaseFeedbackConditionObserver) this.LIZJ.getValue();
    }

    @Override // X.C04WE
    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        if (jCurrentTimeMillis - lLIZ.longValue() < C04WC.LIZ.getValue().longValue() * 1000) {
            return;
        }
        long j = this.LIZ.LJIIL;
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            feedbackManagerLIZ.tj(j, new ALambdaS31S0100100_2(this, j, 4));
        }
    }

    @Override // X.C04WE
    public final void LIZJ(FeedbackHideCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        long j = this.LIZ.LJIIL;
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            feedbackManagerLIZ.iQ0(j, new ALambdaS886S0100000_2(this, 123));
        }
    }

    @Override // X.C04WE
    public final FeedbackCard LIZLLL(long j) {
        FeedItem feedItemZU0;
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null && (feedItemZU0 = feedbackManagerLIZ.zU0(this.LIZ.LJIIL)) != null) {
            return feedItemZU0.feedbackCard;
        }
        return null;
    }

    public InnerFeedbackWithMessageConfig(RoomSession roomSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.LIZ = roomSession;
        this.LIZIZ = dataCenter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 104));
    }
}
