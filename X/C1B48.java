package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerDataError;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestErrorReason;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestResult;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestStatus;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.SingleBannerFilterReason;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B48, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B48 {
    public static final void LIZ(BannerDataError errorType, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, errorType.ordinal());
        eventMapBuilderNewBuilder.appendParam("id", str);
        eventMapBuilderNewBuilder.appendParam("log_pb", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_data_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerDataError", "(Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerDataError;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZIZ(String str, String str2, SingleBannerFilterReason singleBannerFilterReason, String str3) {
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", str);
        eventMapBuilderNewBuilder.appendParam("type", str2);
        if (singleBannerFilterReason != null) {
            numValueOf = Integer.valueOf(singleBannerFilterReason.ordinal());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("filter_reason", numValueOf);
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerFilterMob", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/SingleBannerFilterReason;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(BannerRequestStatus reqStatus, BannerRequestErrorReason bannerRequestErrorReason, BannerRequestResult bannerRequestResult, long j, int i) {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2 = null;
        if ((i & 2) != 0) {
            bannerRequestErrorReason = null;
        }
        if ((i & 4) != 0) {
            bannerRequestResult = null;
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(reqStatus, "reqStatus");
        if (!LocalTest.get().isMLChannelDebugOpen() && (bannerRequestErrorReason == BannerRequestErrorReason.NOT_MATCH_ARCH || bannerRequestErrorReason == BannerRequestErrorReason.NOT_MATCH_PULL_TYPE || bannerRequestErrorReason == BannerRequestErrorReason.BANNER_CACHE_STRATEGY || bannerRequestErrorReason == BannerRequestErrorReason.NOT_SUPPORT_BANNER)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!CacheSetting.LIZ().LJI() && !MLChannelCacheCategoryOpt.LIZ().LJJ()) {
            z = false;
        } else {
            z = true;
        }
        eventMapBuilderNewBuilder.appendParam("cache_replace_mode", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("req_status", reqStatus.ordinal());
        if (bannerRequestErrorReason != null) {
            numValueOf = Integer.valueOf(bannerRequestErrorReason.ordinal());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("error_reason", numValueOf);
        if (bannerRequestResult != null) {
            numValueOf2 = Integer.valueOf(bannerRequestResult.ordinal());
        }
        eventMapBuilderNewBuilder.appendParam("req_result", numValueOf2);
        eventMapBuilderNewBuilder.appendParam("load_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerRequestMob", "(Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerRequestStatus;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerRequestErrorReason;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerRequestResult;J)V", ProfileManager.VERSION);
    }
}
