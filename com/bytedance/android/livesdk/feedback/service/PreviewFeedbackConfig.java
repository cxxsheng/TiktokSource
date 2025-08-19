package com.bytedance.android.livesdk.feedback.service;

import X.C04WE;
import X.C0ZS5;
import X.C277160Amt;
import X.C289910BHu;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewFeedbackConfig implements C04WE {
    public final RoomSession LIZ;
    public final DataCenter LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C04WE
    public final void onLeaveRoom() {
    }

    @Override // X.C04WE
    public final void LIZIZ() {
        PluginProperty<LongSparseArray<Boolean>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW;
        LongSparseArray longSparseArray = new LongSparseArray();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, longSparseArray);
    }

    @Override // X.C04WE
    public final C0ZS5 LJ() {
        return (BaseFeedbackConditionObserver) this.LIZJ.getValue();
    }

    @Override // X.C04WE
    public final void LIZ() {
        PluginProperty<LongSparseArray<Boolean>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW;
        LongSparseArray longSparseArray = new LongSparseArray();
        longSparseArray.put(this.LIZ.LJIIL, Boolean.TRUE);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, longSparseArray);
    }

    @Override // X.C04WE
    public final FeedbackCard LIZLLL(long j) {
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            long j2 = this.LIZ.LJIIL;
            return (FeedbackCard) ((LinkedHashMap) feedbackManagerLIZ.f).get(Long.valueOf(j2));
        }
        return null;
    }

    @Override // X.C04WE
    public final void LIZJ(FeedbackHideCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        PluginProperty<LongSparseArray<Boolean>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW;
        LongSparseArray longSparseArray = new LongSparseArray();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, longSparseArray);
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            feedbackManagerLIZ.f.remove(Long.valueOf(this.LIZ.LJIIL));
        }
    }

    public PreviewFeedbackConfig(RoomSession roomSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.LIZ = roomSession;
        this.LIZIZ = dataCenter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 105));
    }
}
