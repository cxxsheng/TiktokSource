package X;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.FeedLandscapeEntNoPreviewHideSetting;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;

/* renamed from: X.0tT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670630tT0 {
    public static final C1670630tT0 LIZ = new C1670630tT0();
    public static int LIZIZ;
    public static int LIZJ;

    public static boolean LIZJ(Aweme aweme) {
        return LongerVideoProxyService.landscapeService().LIZIZ(aweme);
    }

    public static boolean LIZ(Configuration configuration) {
        int screenWidth;
        int screenHeight;
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return false;
        }
        if (configuration != null) {
            screenWidth = configuration.screenWidthDp;
            screenHeight = configuration.screenHeightDp;
        } else {
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            screenWidth = UIUtils.getScreenWidth(currentActivity);
            Context currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity2 == null) {
                currentActivity2 = AppContextManager.INSTANCE.getApplicationContext();
            }
            screenHeight = UIUtils.getScreenHeight(currentActivity2);
        }
        if (screenWidth <= 0 || screenHeight <= 0 || Math.min(screenWidth, screenHeight) / Math.max(screenWidth, screenHeight) <= 0.5625f) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme) {
        C1692850u2q c1692850u2qLIZ;
        if (((Boolean) FeedLandscapeEntNoPreviewHideSetting.LIZIZ.getValue()).booleanValue() || aweme == null || TextUtils.isEmpty(aweme.getAid()) || !aweme.isSeriesAweme() || !C1693080u3D.LIZLLL(aweme) || C1693080u3D.LJIIIZ(aweme) || (c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ()) == null || !c1692850u2qLIZ.LIZJ() || aweme.getAwemeType() == 133 || aweme.getAwemeType() == 136) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if ((num == null || num.intValue() != 1) && !LongerVideoSizeUtils.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Aweme aweme, String str, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
        eventMapBuilderNewBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZIZ(aweme) ? 1 : 0);
        if (z) {
            eventMapBuilderNewBuilder.appendParam("is_show_in_pinchview", 1);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.LandscapeUtil", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.LandscapeUtil", "mobLandscapeEntranceShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }
}
