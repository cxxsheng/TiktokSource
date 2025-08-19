package X;

import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143510fko {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static boolean LJII;
    public static Disposable LJIIIZ;
    public static Disposable LJIIJ;
    public static final C1143510fko LIZ = new C1143510fko();
    public static String LJIIIIZZ = "";

    public static void LIZIZ(Boolean bool, String str) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            LJIIIZ = DowngradeTriggerServiceImpl.LJI().LJ().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(376), 60));
            LJIIJ = DowngradeTriggerServiceImpl.LJI().LIZLLL().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(377), 60));
            return;
        }
        BaseComponentGroup<? extends ViewModel> mPFGoldBoosterGroup = GoldBoosterDowngradeImpl.LIZ().getMPFGoldBoosterGroup();
        Intrinsics.checkNotNull(mPFGoldBoosterGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup");
        if (((MPFGoldBoosterGroup) mPFGoldBoosterGroup).f.LLFZ()) {
            LJII = true;
            LIZJ(bool, "bottom", "default", str);
        }
    }

    public final void LIZ(String str, boolean z) {
        if (LIZJ) {
            return;
        }
        if (Intrinsics.areEqual(str, "homepage_tab") || Intrinsics.areEqual(str, "six_tab")) {
            LIZJ(Boolean.FALSE, "bottom", "tab", null);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("if_show_in_bottom", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("hide_reason", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_bag_tech_experiment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "sendLuckyBagExperimentMob", "(ZLjava/lang/String;)V", "0");
        if (!LIZJ) {
            LIZJ = true;
        }
    }

    public static void LIZJ(Boolean bool, String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("location", str);
        eventMapBuilderNewBuilder.appendParam("style", str2);
        eventMapBuilderNewBuilder.appendParam("is_first", !LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("resource_url", str3);
        eventMapBuilderNewBuilder.appendParam("is_after_in_privacy", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_bag_tech_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "sendLuckyBagShowTechEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
        if (!LJ) {
            LJ = true;
        }
    }
}
