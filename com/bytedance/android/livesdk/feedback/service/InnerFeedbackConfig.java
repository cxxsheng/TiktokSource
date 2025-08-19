package com.bytedance.android.livesdk.feedback.service;

import X.C04WC;
import X.C04WE;
import X.C0ZS5;
import X.C2359291HGy;
import X.C277160Amt;
import X.C289910BHu;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InnerFeedbackConfig implements C04WE {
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
        if (LiveLandscapeSlideConfig.isSettingExtEnable() && OrientationUtils.LJIIL()) {
            ALogger.i("LiveLandScapeSlideExtUtil", "onInterceptShow is called. skip");
            return;
        }
        if (PreviewLandScapeUtils.INSTANCE.getInitHashCode() != 0 && C2359291HGy.LJII.equals(ProfileManager.VERSION)) {
            return;
        }
        long j = this.LIZ.LJIIL;
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            feedbackManagerLIZ.tj(j, new ALambdaS886S0100000_2(this, 122));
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

    @Override // X.C04WE
    public final void LIZJ(FeedbackHideCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        long j = this.LIZ.LJIIL;
        PluginProperty<LongSparseArray<Boolean>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW;
        LongSparseArray longSparseArray = new LongSparseArray();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, longSparseArray);
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        if (feedbackManagerLIZ != null) {
            feedbackManagerLIZ.iQ0(j, new ALambdaS886S0100000_2(this, BuildConfig.VERSION_CODE));
        }
    }

    public InnerFeedbackConfig(RoomSession roomSession, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.LIZ = roomSession;
        this.LIZIZ = dataCenter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 103));
    }
}
