package com.bytedance.android.livesdk.feedback.condition.observer;

import X.C0ZS4;
import X.C904010ZRs;
import X.C904080ZRz;
import com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver;
import com.bytedance.android.livesdk.feedback.service.LiveRoomPublicScreenFeedbackConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveRoomFeedbackConditionObserver extends FeedbackCommonObserver {
    public Disposable LIZLLL;
    public boolean LJ;

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver, com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver, X.C0ZS5
    public final void reset() {
        super.reset();
        this.LJ = false;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver, com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver, X.C0ZS5
    public final void startFeedbackObserve() {
        super.startFeedbackObserve();
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        List<C0ZS4<Object>> triggerActions = getTriggerActions();
        C904010ZRs c904010ZRs = new C904010ZRs(getDataCenter());
        bindThisHandleAction(c904010ZRs, new ALambdaS906S0100000_22(this, 193));
        c904010ZRs.startObserve();
        triggerActions.add(c904010ZRs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRoomFeedbackConditionObserver(LiveRoomPublicScreenFeedbackConfig config, C904080ZRz feedbackSession, DataCenter dataCenter) {
        super(config, feedbackSession, dataCenter);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(feedbackSession, "feedbackSession");
    }
}
