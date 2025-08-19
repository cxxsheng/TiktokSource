package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.mob.ReminderMobHelper$mobCheckC2Nearby$1;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0bzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998990bzi {
    public static volatile Long LIZIZ;
    public static Integer LIZJ;
    public static int LJ;
    public static final HashSet<Integer> LIZ = new HashSet<>();
    public static final Keva LIZLLL = Keva.getRepo("nearby_move_reminder_repo_new");

    public static void LIZ(EventMapBuilder paramBuilder) {
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabView("homepage_groupon") != null) {
            boolean z = GrouponTabMovingReminder.LJII;
            if (C998980bzh.LJFF()) {
                paramBuilder.appendParam("groupon_guide_type", ProfileManager.VERSION);
            } else {
                if (C998980bzh.LIZLLL()) {
                    return;
                }
                paramBuilder.appendParam("groupon_guide_type", "2");
            }
        }
    }

    public static void LIZIZ(boolean z) {
        boolean z2 = false;
        if (z) {
            if (LIZIZ == null && C2401111IsM.LIZIZ.z7()) {
                boolean z3 = GrouponTabMovingReminder.LJII;
                if (C998980bzh.LJFF()) {
                    Keva keva = LIZLLL;
                    int i = keva.getInt("enter_times", 0) + 1;
                    LIZJ = Integer.valueOf(i);
                    keva.storeInt("enter_times", i);
                }
            }
            LJ++;
            C976390bPG c976390bPG = NearbyPageConfig.Companion;
            NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
            c976390bPG.getClass();
            NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
            if (nearbyPageConfigLIZ != null && nearbyPageConfigLIZ.nearbyFirstGuide() != null) {
                HashMap map = new HashMap();
                map.put("has_groupon", C547560LSt.LIZ(Boolean.valueOf(C2401111IsM.LIZIZ.z7())));
                boolean z4 = GrouponTabMovingReminder.LJII;
                map.put("need_show_guide", C547560LSt.LIZ(Boolean.valueOf(C998980bzh.LJFF())));
                if (LJ == 1) {
                    z2 = true;
                }
                map.put("is_first_enter_nearby", C547560LSt.LIZ(Boolean.valueOf(z2)));
                C1002310c54.LIZJ("homepage_life_guidance_first_enter_full", map);
            }
        } else if (C2401111IsM.LIZIZ.z7()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ReminderMobHelper$mobCheckC2Nearby$1(null), 2, null);
        }
        LIZIZ = Long.valueOf(System.currentTimeMillis());
    }

    public static void LIZLLL(String guideType, String eventName) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1002310c54.LIZJ(eventName, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("guide_type", guideType)));
    }

    public static void LIZJ(int i, String guideType, String eventName) {
        String str;
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        switch (i) {
            case 1:
                str = "CTA";
                break;
            case 2:
                str = "blank";
                break;
            case 3:
                str = "click_tab";
                break;
            case 4:
                str = "others";
                break;
            case 5:
                str = "close";
                break;
            case 6:
                str = "known";
                break;
            default:
                str = "";
                break;
        }
        C1002310c54.LIZJ(eventName, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_area", str), TuplesKt.to("guide_type", guideType)));
    }

    public static void LJ(boolean z, int i, C999000bzj c999000bzj) {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        boolean z2;
        Integer num;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        String str = null;
        if (nearbyPageConfigLIZ != null) {
            guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide();
        } else {
            guideTypeModelNearbyFirstGuide = null;
        }
        boolean z3 = true;
        if (z) {
            LIZ.add(Integer.valueOf(i));
        } else {
            if (LIZ.contains(Integer.valueOf(i))) {
                return;
            }
            if (i == 2) {
                boolean z4 = GrouponTabMovingReminder.LJII;
                if (C998980bzh.LIZLLL()) {
                    return;
                }
            } else if (i == 1 || i == 5) {
                boolean z5 = GrouponTabMovingReminder.LJII;
                if (!C998980bzh.LIZ(guideTypeModelNearbyFirstGuide)) {
                    return;
                }
            }
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabView("homepage_groupon") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("guide_type", i);
        eventMapBuilderNewBuilder.appendParam("groupon_tab_exist", C547560LSt.LIZ(Boolean.valueOf(z2)));
        Long l = LIZIZ;
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - l.longValue());
        }
        eventMapBuilderNewBuilder.appendParam("load_times", (Object) null);
        if ((i == 1 || i == 5) && (num = LIZJ) != null) {
            eventMapBuilderNewBuilder.appendParam("first_cold_start_times", num.intValue());
        }
        if (!z) {
            if (c999000bzj != null) {
                str = c999000bzj.LJII;
            }
            eventMapBuilderNewBuilder.appendParam("err_msg", str);
        }
        if (c999000bzj != null) {
            Long l2 = c999000bzj.LIZJ;
            if (l2 != null && l2.longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("skylight_close_duration", l2.longValue() - C547560LSt.LIZJ(0L, LIZIZ));
            }
            Long l3 = c999000bzj.LIZIZ;
            if (l3 != null && l3.longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("first_diamond_duration", l3.longValue() - C547560LSt.LIZJ(0L, LIZIZ));
            }
            Long l4 = c999000bzj.LJI;
            if (l4 != null && l4.longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("diamond_delay_time", l4.longValue());
            }
            Long l5 = c999000bzj.LJ;
            if (l5 != null && l5.longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("tryshow_duration", System.currentTimeMillis() - l5.longValue());
            }
            Boolean bool = c999000bzj.LJFF;
            if (bool != null) {
                eventMapBuilderNewBuilder.appendParam("scroll_tab", C547560LSt.LIZ(Boolean.valueOf(bool.booleanValue())));
            }
            Integer num2 = c999000bzj.LIZ;
            if (num2 != null) {
                eventMapBuilderNewBuilder.appendParam("skylight_open_times", num2.intValue());
            }
            eventMapBuilderNewBuilder.appendParam("trigger_type", c999000bzj.LIZLLL);
            if (guideTypeModelNearbyFirstGuide != null) {
                eventMapBuilderNewBuilder.appendParam("setting_data_from", guideTypeModelNearbyFirstGuide.getDataFrom());
            }
        }
        if (LJ != 1) {
            z3 = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_enter_nearby", C547560LSt.LIZ(Boolean.valueOf(z3)));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_life_guidance_show_result", mapBuilder);
    }
}
