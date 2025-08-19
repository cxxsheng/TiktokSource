package com.bytedance.android.livesdk.feedback;

import X.C04WB;
import X.C289910BHu;
import X.InterfaceC910080ZgJ;
import X.InterfaceC915200ZoZ;
import android.content.Context;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.MaxSizeList;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class LiveFeedbackService implements ILiveFeedbackService {
    public FeedbackCard cacheInnerFeedbackCard;
    public final Map<Long, Long> roomFeedbackCache = new LinkedHashMap();
    public final MaxSizeList<Long> cacheReadRoomInfo = new MaxSizeList<>(10);

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public FeedbackCard getCacheInnerFeedbackCard() {
        return this.cacheInnerFeedbackCard;
    }

    public final Map<Long, Long> getRoomFeedbackCache() {
        return this.roomFeedbackCache;
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void resetFeedbackCardCanShowInPreview() {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_IS_FEEDBACK_CARD_CAN_SHOW_PREVIEW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public boolean enableFeedbackCardPay() {
        Boolean value = C04WB.LIZ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public long getFeedbackShowTime() {
        Long lLIZ = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        return lLIZ.longValue();
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public String getRecentRoomIds() {
        if (this.cacheReadRoomInfo.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(this.cacheReadRoomInfo, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public boolean isFeedbackCardCanShowInPreview() {
        Boolean boolLIZ = LivePluginProperties.LIVE_IS_FEEDBACK_CARD_CAN_SHOW_PREVIEW.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void setCacheInnerFeedbackCard(FeedbackCard cacheInnerFeedback) {
        Intrinsics.checkNotNullParameter(cacheInnerFeedback, "cacheInnerFeedback");
        this.cacheInnerFeedbackCard = cacheInnerFeedback;
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void clearPreviewRoomShowCache(Long l) {
        TypeIntrinsics.asMutableMap(this.roomFeedbackCache).remove(l);
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void clearRoomFeedbackInfo(Long l) {
        PluginProperty<LongSparseArray<Boolean>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW;
        LongSparseArray longSparseArray = new LongSparseArray();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, longSparseArray);
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void updateFeedbackShowTime(long j) {
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME;
        Long lValueOf = Long.valueOf(j);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public void saveRecentRoomId(long j) {
        if (!this.cacheReadRoomInfo.contains(Long.valueOf(j))) {
            this.cacheReadRoomInfo.add(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public boolean roomEnableFeedbackView(Long l) {
        Boolean bool;
        if (l == null) {
            return false;
        }
        l.longValue();
        LongSparseArray<Boolean> longSparseArrayLIZ = LivePluginProperties.LIVE_PREVIEW_ENABLE_FEEDBACK_VIEW.LIZ();
        if (longSparseArrayLIZ == null || (bool = longSparseArrayLIZ.get(l.longValue())) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public boolean hitPreviewRoomShowCache(Long l, Long l2) {
        if (l == null) {
            return false;
        }
        l.longValue();
        Long l3 = this.roomFeedbackCache.get(l);
        if (l3 == null) {
            return false;
        }
        long jLongValue = l3.longValue();
        if (l2 == null || jLongValue != l2.longValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService
    public InterfaceC915200ZoZ createFeedbackView(Context context, InterfaceC910080ZgJ callback, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new LiveFeedbackLynxView(context, callback, i);
    }
}
