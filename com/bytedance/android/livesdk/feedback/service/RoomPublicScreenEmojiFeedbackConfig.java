package com.bytedance.android.livesdk.feedback.service;

import X.C0ZS5;
import X.C0ZSC;
import X.C0ZW2;
import X.C279640Aqt;
import X.C904080ZRz;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomPublicScreenEmojiFeedbackConfig extends RoomLightFeedbackConfig {
    public final Lazy LJFF;

    @Override // com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig, X.C04WE
    public final C0ZS5 LJ() {
        return (BaseFeedbackConditionObserver) this.LJFF.getValue();
    }

    @Override // com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig, X.C04WE
    public final FeedbackCard LIZLLL(long j) {
        FeedItem feedItemZU0;
        Room room;
        FeedbackCard feedbackCard;
        Integer num;
        C0ZSC c0zscLIZ = C279640Aqt.LIZ();
        if (c0zscLIZ == null || (feedItemZU0 = c0zscLIZ.zU0(j)) == null || (room = feedItemZU0.getRoom()) == null || (feedbackCard = room.mFeedbackCard) == null || (num = feedbackCard.inflowFeedbackType) == null || num.intValue() != 10) {
            return null;
        }
        return feedbackCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomPublicScreenEmojiFeedbackConfig(C0ZW2 lightContext, C904080ZRz feedbackSession, DataCenter dataCenter) {
        super(lightContext, feedbackSession, dataCenter);
        Intrinsics.checkNotNullParameter(lightContext, "lightContext");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS296S0300000_22(this, feedbackSession, dataCenter, 40));
    }
}
