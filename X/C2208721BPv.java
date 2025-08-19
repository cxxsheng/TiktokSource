package X;

import Y.ACallableS410S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dpf.scenario.FeedEventCenter;
import com.ss.android.ugc.aweme.experiment.JankMethodOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1BPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208721BPv {
    public static void LJI() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("notice_type", "yellow_dot");
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_social_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.experiment.MainPageMobHelper", "com.ss.android.ugc.aweme.main.experiment.MainPageMobHelper", "mobFeedFollowNoticeWhenAtRecommend", "(Z)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LIZIZ(Aweme aweme) {
        String strLIZIZ;
        String strLIZIZ2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZJ = "";
        if (C16EO.LIZIZ(aweme) == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C16EO.LIZIZ(aweme);
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strLIZIZ);
        if (C16EO.LIZIZ(aweme) == null) {
            strLIZIZ2 = "";
        } else {
            strLIZIZ2 = C16EO.LIZIZ(aweme);
        }
        eventMapBuilderNewBuilder.appendParam("item_id", strLIZIZ2);
        if (C16EO.LIZJ(aweme) != null) {
            strLIZJ = C16EO.LIZJ(aweme);
        }
        eventMapBuilderNewBuilder.appendParam("author_id", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        return eventMapBuilderNewBuilder;
    }

    public static String LIZ(int i) {
        if (i == 1) {
            return "click_follow_tab";
        }
        if (i == 0) {
            return "click_hot_tab";
        }
        if (i == 7) {
            return "click_fresh_tab";
        }
        if (i != 30 && i != 57 && i != 49 && i != 73 && i != 76) {
            if (i == 37) {
                return "click_ecom_tab";
            }
            if (i == 22) {
                return "click_familiar_tab";
            }
            if (i == 44) {
                return "click_more_tab";
            }
            if (i == 31) {
                return "click_learn_tab";
            }
            if (i != 50) {
                if (i == 39) {
                    return "click_hangout_tab";
                }
                if (i == 53) {
                    return "click_pad_campaign";
                }
                if (i == 54) {
                    return "click_homepage_pad_hot";
                }
                if (i == 55) {
                    return "click_homepage_pad_web";
                }
                if (i == 51) {
                    return "click_activity_tab";
                }
                if (i == 61) {
                    return "click_activity2_tab";
                }
                if (i == 62) {
                    return "click_activity3_tab";
                }
                if (i == 52) {
                    return "click_homepage_shopping_lite";
                }
                if (i == 64) {
                    return "click_homepage_novel_lite";
                }
                if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    if (i != 74) {
                        return "click_hot_tab";
                    }
                    return "click_tab";
                }
            }
        }
        return "click";
    }

    public static String LIZJ(int i) {
        if (i == 1) {
            return "homepage_follow";
        }
        if (i == 0) {
            return "homepage_hot";
        }
        if (i == 7) {
            return "homepage_fresh";
        }
        if (i == 22) {
            return "homepage_familiar";
        }
        if (i == 37) {
            return "homepage_ecom";
        }
        if (i == 44) {
            return "homepage_more";
        }
        if (i == 31) {
            return "homepage_learn";
        }
        if (i == 49) {
            return "homepage_tablive";
        }
        if (i == 39) {
            return "homepage_hangout";
        }
        if (i == 53) {
            return "pad_campaign";
        }
        if (i == 54) {
            return "homepage_pad_hot";
        }
        if (i == 55) {
            return "pad_web";
        }
        if (i == 52) {
            return "homepage_shopping_lite";
        }
        if (i == 64) {
            return "homepage_novel_lite";
        }
        if (i == 72) {
            return "homepage_video_hotsoon";
        }
        if (i == 70) {
            return "combine_tab";
        }
        C1BTA c1bta = C1BTA.LIZIZ;
        String tabId = c1bta.getTabId(i);
        if (c1bta.LJIILLIIL(tabId)) {
            return ActivityTopicTabServiceImpl.LJJIII().LJJIFFI(tabId);
        }
        if (EzHomePage.getTopTabAbility() != null) {
            String enterFromByType = EzHomePage.getTopTabAbility().getEnterFromByType(tabId);
            if (!TextUtils.isEmpty(enterFromByType)) {
                return enterFromByType;
            }
        }
        return "homepage_hot";
    }

    public static void LJII(Aweme aweme, String str, String str2, String str3) {
        String strLIZIZ;
        String string;
        if (str2 != null && !str2.isEmpty()) {
            HashMap map = new HashMap();
            if ("homepage_hot".equals(str2)) {
                if (C16EO.LIZIZ(aweme) != null) {
                    strLIZIZ = C16EO.LIZIZ(aweme);
                } else {
                    strLIZIZ = "";
                }
                map.put("item_id", strLIZIZ);
                if (aweme != null && aweme.getVideoControl() != null) {
                    string = Integer.toString(aweme.getVideoControl().showProgressBar);
                } else {
                    string = "0";
                }
                map.put("is_progress", string);
            }
            LJIIIIZZ(aweme, str, str2, str3, map);
        }
    }

    public static void LJIIIIZZ(Aweme aweme, String str, String str2, String str3, Map map) {
        if (str2 != null && !str2.isEmpty()) {
            EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme);
            eventMapBuilderLIZIZ.appendParam("refresh_method", str3);
            if (!map.isEmpty()) {
                eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) map);
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.onRefreshMob(str2, eventMapBuilderLIZIZ.builder(), str);
                FeedEventCenter.LIZ.LIZIZ(str2, str, eventMapBuilderLIZIZ.builder());
            }
        }
    }

    public static void LIZLLL(int i, Aweme aweme, String str, String str2, String str3, String str4) {
        if (str2 != null && !str2.isEmpty()) {
            if (str3.equals(LIZJ(39))) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C1BKR.LIZIZ.LJJ(str2, eventMapBuilderNewBuilder);
                LJ(str, aweme, i, str2, str3, str4, eventMapBuilderNewBuilder.builder());
                return;
            }
            LJ(str, aweme, i, str2, str3, str4, null);
        }
    }

    public static void LJFF(final int i, final String str, final String str2, final int i2, final boolean z, final String str3, final String str4) {
        Runnable runnable = new Runnable() { // from class: X.0cbM
            @Override // java.lang.Runnable
            public final void run() {
                String str5;
                int i3;
                int i4;
                String str6 = str;
                String str7 = str2;
                boolean z2 = z;
                String str8 = str3;
                String str9 = str4;
                int i5 = i;
                int i6 = i2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str6);
                eventMapBuilderNewBuilder.appendParam("notice_type", str7);
                if (z2) {
                    str5 = "show";
                } else {
                    str5 = "click";
                }
                eventMapBuilderNewBuilder.appendParam("action_type", str5);
                if (str8 != null && str9 != null) {
                    eventMapBuilderNewBuilder.appendParam("author_id", str8);
                    eventMapBuilderNewBuilder.appendParam("author_type", str9);
                }
                if (i5 > 0) {
                    eventMapBuilderNewBuilder.appendParam("show_cnt", i5);
                }
                if (i6 > 0) {
                    eventMapBuilderNewBuilder.appendParam("number_cnt", Math.min(i6, 99));
                }
                C1022340cbN c1022340cbNLJIILIIL = C2397141Ilx.LIZIZ.LJJIII().LJIILIIL();
                if (c1022340cbNLJIILIIL != null) {
                    int i7 = 1;
                    if (c1022340cbNLJIILIIL.LIZ > 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("high_value_live", i3);
                    if (c1022340cbNLJIILIIL.LIZJ > 0) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("high_value_recent_update", i4);
                    if (c1022340cbNLJIILIIL.LIZIZ <= 0) {
                        i7 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("normal_live", i7);
                }
                eventMapBuilderNewBuilder.appendParam("source", C142S.LJIIIZ);
                String str10 = C142S.LJIIJ;
                if (str10 != null) {
                    eventMapBuilderNewBuilder.appendParam("new_source", str10);
                }
                C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
                eventMapBuilderNewBuilder.appendParam("is_from_message_reach", Boolean.valueOf(MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.experiment.MainPageMobHelper", "com.ss.android.ugc.aweme.main.experiment.MainPageMobHelper", "lambda$mobFeedFollowNoticeWhenAtFollow$0", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;II)V", ProfileManager.VERSION);
            }
        };
        if (((Boolean) JankMethodOptAB.LIZLLL.getValue()).booleanValue()) {
            Task.call(new ACallableS410S0100000_23(runnable, 32), MobClickHelper.getExecutorService());
        } else {
            runnable.run();
        }
    }

    public static void LJ(String str, Aweme aweme, int i, String str2, String str3, String str4, Map<String, String> map) {
        if (str2 != null && !str2.isEmpty()) {
            EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme);
            eventMapBuilderLIZIZ.appendParam("enter_from", str3);
            eventMapBuilderLIZIZ.appendParam("enter_method", str4);
            eventMapBuilderLIZIZ.appendParam("tab_order", i);
            if ((map instanceof HashMap) && !map.isEmpty()) {
                eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) map);
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                if (C1BTA.LIZIZ.LJJIIJ(str2)) {
                    topTabAbility.onEnterMob(str2, eventMapBuilderLIZIZ.builder(), str);
                    return;
                }
                Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
                Bundle bundle = new Bundle();
                for (Map.Entry<String, String> entry : mapBuilder.entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
                topTabAbility.onEnter(str2, bundle, str);
            }
        }
    }
}
