package X;

import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.experiment.NearbyGrouponSecondReminderSetting;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingRemindSetting;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.fence.MovingGuideFrequency;
import kotlin.Pair;

/* renamed from: X.0bzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998980bzh {
    public static boolean LIZIZ() {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ == null || (guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide()) == null) {
            return false;
        }
        if (!GrouponTabMovingReminder.LJII && !GrouponTabMovingReminder.LJIIIZ.getBoolean(LIZJ(guideTypeModelNearbyFirstGuide, true), false)) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        NearbyPageConfig nearbyPageConfigLIZ;
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        if (!C2401111IsM.LIZIZ.z7()) {
            return false;
        }
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(nearbyPageType);
        if ((nearbyPageConfigLIZ2 == null || (guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ2.nearbyFirstGuide()) == null || guideTypeModelNearbyFirstGuide.getGuideType() != 5) && ((nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType)) == null || nearbyPageConfigLIZ.nearbyDiamondOfflineGuide() == null)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null) {
            guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide();
        } else {
            guideTypeModelNearbyFirstGuide = null;
        }
        if (!GrouponTabMovingReminder.LJII && LIZ(guideTypeModelNearbyFirstGuide) && LJ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null) {
            guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide();
        } else {
            guideTypeModelNearbyFirstGuide = null;
        }
        long j = GrouponTabMovingReminder.LJIIIZ.getLong(LIZJ(guideTypeModelNearbyFirstGuide, false), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLIZ = ((C999100bzt) GrouponTabMovingRemindSetting.LIZIZ.getValue()).LIZ() * 24 * 60 * 60 * 1000;
        if (j == 0 || jCurrentTimeMillis - j <= jLIZ) {
            return false;
        }
        return true;
    }

    public static Pair LJI() {
        boolean z;
        Boolean boolValueOf;
        GuideTypeModel guideTypeModelNearbySecondGuide;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null && (guideTypeModelNearbySecondGuide = nearbyPageConfigLIZ.nearbySecondGuide()) != null && guideTypeModelNearbySecondGuide.getGuideType() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(nearbyPageType);
            if (nearbyPageConfigLIZ2 != null && nearbyPageConfigLIZ2.nearbySecondGuide() != null) {
                return new Pair(Boolean.FALSE, "mis_type");
            }
            return new Pair(Boolean.FALSE, "no_guide_config");
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabView("homepage_groupon") != null) {
            NearbyPageConfig nearbyPageConfigLIZ3 = C976390bPG.LIZ(nearbyPageType);
            if (nearbyPageConfigLIZ3 != null) {
                boolValueOf = Boolean.valueOf(nearbyPageConfigLIZ3.needRequestDiamond());
            } else {
                boolValueOf = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf, true)) {
                return new Pair(Boolean.FALSE, "request_setting");
            }
            if (GrouponTabMovingReminder.LJII) {
                return new Pair(Boolean.FALSE, "shown_first");
            }
            if (((Boolean) NearbyGrouponSecondReminderSetting.LIZJ.getValue()).booleanValue() && !LIZIZ()) {
                return new Pair(Boolean.FALSE, "first_not_show");
            }
            if (LIZLLL()) {
                return new Pair(Boolean.FALSE, "expiration");
            }
            return new Pair(Boolean.TRUE, null);
        }
        return new Pair(Boolean.FALSE, "group_not_exist");
    }

    public static boolean LIZ(GuideTypeModel guideTypeModel) {
        boolean z;
        boolean zLJ;
        String strLIZJ = LIZJ(guideTypeModel, true);
        Keva keva = GrouponTabMovingReminder.LJIIIZ;
        if (!keva.getBoolean(strLIZJ, false)) {
            return true;
        }
        if (guideTypeModel != null) {
            MovingGuideFrequency frequency = guideTypeModel.getFrequency();
            if (guideTypeModel.getGuideType() == 5 && frequency != null) {
                boolean z2 = keva.getBoolean("key_enter_groupon_by_guide", false);
                if (C1003610c7A.LJI(keva, "key_dylite_first_guide_frequency", C547560LSt.LIZIZ(7, Integer.valueOf(frequency.getDayRange())), false) < C547560LSt.LIZIZ(3, Integer.valueOf(frequency.getMaxTimes()))) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zLJ2 = C1003610c7A.LJ(keva, "key_dylite_first_guide_frequency", C547560LSt.LIZIZ(1, Integer.valueOf(frequency.getGuideTimes())), C547560LSt.LIZIZ(7, Integer.valueOf(frequency.getDayRange())));
                int iLIZIZ = C547560LSt.LIZIZ(0, frequency.getIntervalDay());
                if (iLIZIZ > 0) {
                    zLJ = C1003610c7A.LJ(keva, "key_dylite_first_guide_frequency", 1, iLIZIZ);
                } else {
                    zLJ = true;
                }
                if (!z2 && z && zLJ2 && zLJ) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static String LIZJ(GuideTypeModel guideTypeModel, boolean z) {
        if (guideTypeModel != null && guideTypeModel.getGuideType() == 5) {
            if (z) {
                return "first_guide_has_shown_new";
            }
            return "second_banner_guide_first_show_time_new";
        }
        if (z) {
            return "first_guide_has_shown";
        }
        if (((Boolean) NearbyGrouponSecondReminderSetting.LIZJ.getValue()).booleanValue()) {
            return "second_banner_guide_first_show_time";
        }
        return "second_banner_guide_first_show_time_new";
    }
}
