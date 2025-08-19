package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2720;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentVid;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageMicroGameExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageTest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343201Et {
    public static Integer LIZ(String str) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        try {
            JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
            if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject(str)) != null && (jsonElement = asJsonObject.get("val")) != null) {
                return Integer.valueOf(jsonElement.getAsInt());
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.boo2.lan31", "gpre10expva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(Keva keva) {
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Integer numLIZ = LIZ(LandingPageOptExperiment.REPO_LAUNCH_LANDING_PAGE_OPT);
        if (numLIZ != null) {
            intValue = numLIZ.intValue();
        } else {
            intValue = ABManager.getInstance().getIntValue(true, LandingPageOptExperiment.REPO_LAUNCH_LANDING_PAGE_OPT, 31744, 0);
        }
        keva.storeInt(LandingPageOptExperiment.REPO_LAUNCH_LANDING_PAGE_OPT, intValue);
        Integer numLIZ2 = LIZ(LandingPageTest.REPO_LAUNCH_LANDING_PAGE_TEST);
        if (numLIZ2 != null) {
            intValue2 = numLIZ2.intValue();
        } else {
            intValue2 = ABManager.getInstance().getIntValue(true, LandingPageTest.REPO_LAUNCH_LANDING_PAGE_TEST, 31744, 0);
        }
        keva.storeInt(LandingPageTest.REPO_LAUNCH_LANDING_PAGE_TEST, intValue2);
        Integer numLIZ3 = LIZ(LandingPageOptExperimentV2680.REPO_LAUNCH_LANDING_PAGE_OPT_V2680);
        if (numLIZ3 != null) {
            intValue3 = numLIZ3.intValue();
        } else {
            intValue3 = ABManager.getInstance().getIntValue(true, LandingPageOptExperimentV2680.REPO_LAUNCH_LANDING_PAGE_OPT_V2680, 31744, 0);
        }
        keva.storeInt(LandingPageOptExperimentV2680.REPO_LAUNCH_LANDING_PAGE_OPT_V2680, intValue3);
        Integer numLIZ4 = LIZ(LandingPageOptExperimentV2710.REPO_LAUNCH_LANDING_PAGE_OPT_V2710);
        if (numLIZ4 != null) {
            intValue4 = numLIZ4.intValue();
        } else {
            intValue4 = ABManager.getInstance().getIntValue(true, LandingPageOptExperimentV2710.REPO_LAUNCH_LANDING_PAGE_OPT_V2710, 31744, 0);
        }
        keva.storeInt(LandingPageOptExperimentV2710.REPO_LAUNCH_LANDING_PAGE_OPT_V2710, intValue4);
        Integer numLIZ5 = LIZ(LandingPageClientExperimentValueV2670.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2670);
        if (numLIZ5 != null) {
            intValue5 = numLIZ5.intValue();
        } else {
            intValue5 = ABManager.getInstance().getIntValue(true, LandingPageClientExperimentValueV2670.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2670, 31744, 0);
        }
        keva.storeInt(LandingPageClientExperimentValueV2670.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2670, intValue5);
        Integer numLIZ6 = LIZ(LandingPageClientExperimentValueV2720.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2720);
        if (numLIZ6 != null) {
            intValue6 = numLIZ6.intValue();
        } else {
            intValue6 = ABManager.getInstance().getIntValue(true, LandingPageClientExperimentValueV2720.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2720, 31744, 0);
        }
        keva.storeInt(LandingPageClientExperimentValueV2720.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2720, intValue6);
        Integer numLIZ7 = LIZ(LandingPageMicroGameExperiment.REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT);
        if (numLIZ7 != null) {
            intValue7 = numLIZ7.intValue();
        } else {
            intValue7 = ABManager.getInstance().getIntValue(true, LandingPageMicroGameExperiment.REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT, 31744, 0);
        }
        keva.storeInt(LandingPageMicroGameExperiment.REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT, intValue7);
        Integer numLIZ8 = LIZ(LandingPageClientInGroupValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_IN_GROUP_VALUE);
        if (numLIZ8 != null) {
            intValue8 = numLIZ8.intValue();
        } else {
            intValue8 = ABManager.getInstance().getIntValue(true, LandingPageClientInGroupValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_IN_GROUP_VALUE, 31744, 0);
        }
        keva.storeInt(LandingPageClientInGroupValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_IN_GROUP_VALUE, intValue8);
        Integer numLIZ9 = LIZ(LandingPageClientExperimentValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE);
        if (numLIZ9 != null) {
            intValue9 = numLIZ9.intValue();
        } else {
            intValue9 = ABManager.getInstance().getIntValue(true, LandingPageClientExperimentValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE, 31744, 0);
        }
        keva.storeInt(LandingPageClientExperimentValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE, intValue9);
        keva.storeString(LandingPageClientExperimentVid.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VID, ABManager.getInstance().getStringValue(true, "launch_landing_page_client_experiment_vid", 31744, ""));
    }
}
