package X;

import Y.AConsumerS112S0100000_25;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.entrance.TipsFrame;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143490fkm {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL = true;
    public static Disposable LJ;
    public static Disposable LJFF;

    public static void LIZ(boolean z) {
        String str;
        if (!z) {
            if (LIZJ) {
                return;
            } else {
                str = "sdk_ug_resource_show";
            }
        } else {
            str = "sdk_ug_resource_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", "feed");
        if (z) {
            eventMapBuilderNewBuilder.appendParam("button_type", "open");
            eventMapBuilderNewBuilder.appendParam("button_name", "open");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagStat", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagStat", "sendSDKEvent", "(Z)V", "0");
        if (!z) {
            LIZJ = true;
        }
    }

    public static void LIZIZ(String str, String str2, Integer num, String str3, int i) {
        String activityId;
        int iIntValue;
        int iIntValue2;
        String str4;
        String str5 = str3;
        String str6 = str2;
        String activityName = str;
        if ((i & 1) != 0) {
            activityId = "";
        } else {
            activityId = null;
        }
        if ((i & 2) != 0) {
            activityName = "";
        }
        if ((i & 4) != 0) {
            str6 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        if (LIZ && TextUtils.isEmpty(activityName)) {
            return;
        }
        BaseComponentGroup<? extends ViewModel> mPFGoldBoosterGroup = GoldBoosterDowngradeImpl.LIZ().getMPFGoldBoosterGroup();
        Intrinsics.checkNotNull(mPFGoldBoosterGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup");
        if (((MPFGoldBoosterGroup) mPFGoldBoosterGroup).f.LLFZ()) {
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = TipsFrame.LJIIIZ;
            }
            if (str5 == null) {
                str4 = TipsFrame.LJIIJ;
            } else {
                str4 = str5;
            }
            LIZJ(iIntValue2, str4, activityId, activityName, str6, null);
            LIZ(false);
        }
        if (HomePageDLiteTabServiceDummy.LIZ().isLuckyBagRightFirstEntrance()) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = TipsFrame.LJIIIZ;
            }
            if (str5 == null) {
                str5 = TipsFrame.LJIIJ;
            }
            LIZJ(iIntValue, str5, activityId, activityName, str6, null);
        }
        if (LIZ || !TextUtils.isEmpty(activityName)) {
            return;
        }
        LIZ = true;
    }

    public static void LIZJ(int i, String str, String str2, String str3, String str4, HashMap map) {
        String str5;
        int i2;
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            str5 = "lucky_bag_bottom";
        } else if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            str5 = "lucky_bag_top_right";
        } else {
            str5 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (i == 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("bubble", i2);
        eventMapBuilderNewBuilder.appendParam("bubble_name", str);
        eventMapBuilderNewBuilder.appendParam("activity_id", str2);
        eventMapBuilderNewBuilder.appendParam("activity_name", str3);
        eventMapBuilderNewBuilder.appendParam("position", str5);
        eventMapBuilderNewBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (!TextUtils.isEmpty(str4)) {
            eventMapBuilderNewBuilder.appendParam("leave_time", str4);
        }
        if (LIZLLL) {
            LIZLLL = false;
            eventMapBuilderNewBuilder.appendParam("launch_duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
            eventMapBuilderNewBuilder.toString();
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            LJ = DowngradeTriggerServiceImpl.LJI().LJ().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(mapBuilder, (Map<String, String>) 103), 59));
            LJFF = DowngradeTriggerServiceImpl.LJI().LIZLLL().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(mapBuilder, (Map<String, String>) 104), 59));
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_bag_show", mapBuilder, "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagStat", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagStat", "sendLuckyBagShowEvent", "(Ljava/util/Map;)V", "0");
        }
        C1138780fdB.LIZIZ("lucky_bag");
    }
}
