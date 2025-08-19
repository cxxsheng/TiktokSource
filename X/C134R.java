package X;

import android.app.ApplicationExitInfo;
import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureSessionTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.134R, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134R extends C19948612uf implements InterfaceC19936012sd {
    public static final C134R b = new C134R();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureSessionTypeConfig fTypeSession;
        long jCurrentTimeMillis;
        ApplicationExitInfo applicationExitInfoLIZJ;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeSession = features.getFTypeSession()) != null && fTypeSession.getEnable()) {
            C134U.LIZIZ.getClass();
            C134U.LIZJ = true;
            if (c) {
                c = false;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.13BK
                    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_tab_stay_time", "graphic_playtime", "livesdk_live_window_duration", "livesdk_live_play", "livesdk_live_duration", "close_comment", "video_play", "enter_personal_tab"});
                    public static final Map<String, String> c = MapsKt__MapsKt.mapOf(new Pair("popview_show", "se_popview_show_cnt"), new Pair("video_block", "se_block_cnt"), new Pair("click_back_quit", "se_back_cnt"), new Pair("enter_homepage_hot", "se_hot_tab_cnt"), new Pair("enter_homepage_follow", "se_follow_tab_cnt"), new Pair("enter_homepage_familiar", "se_familiar_tab_cnt"), new Pair("shoot", "se_shoot_cnt"), new Pair("plus_entrance_click", "se_plus_cnt"), new Pair("enter_search", "se_search_cnt"), new Pair("enter_homepage_friends", "se_friend_tab_cnt"), new Pair("enter_homepage_message", "se_notification_tab_cnt"), new Pair("enter_personal_homepage", "se_profile_tab_cnt"), new Pair("enter_homepage_ecom", "se_mall_tab_cnt"), new Pair("graphic_playtime", "se_graphic_vv_cnt"), new Pair("realtime_click", "se_ad_click"), new Pair("livesdk_live_window_show", "se_live_window_show"), new Pair("livesdk_live_window_cover_click", "se_live_window_click"), new Pair("livesdk_live_play", "se_live_inner_cnt"), new Pair("video_play_finish", "se_finish_cnt"), new Pair("like", "se_video_like_cnt"), new Pair("click_comment_button", "se_comment_click_cnt"), new Pair("comment_duration", "se_view_comment_cnt"), new Pair("like_comment", "se_comment_like_cnt"), new Pair("post_comment", "se_post_comment_cnt"), new Pair("follow", "se_follow_cnt"), new Pair("enter_personal_detail", "se_enter_others_detail"), new Pair("favourite_video", "se_favourite_cnt"), new Pair("share_video", "se_video_share_cnt"), new Pair("dislike", "se_dislike_cnt"), new Pair("anchor_entrance_show", "se_anchor_show"), new Pair("anchor_entrance_click", "se_anchor_click"), new Pair("livesdk_show_product", "se_product_show"), new Pair("show_product", "se_product_show"), new Pair("livesdk_click_product", "se_product_click"), new Pair("click_product", "se_product_click"), new Pair("add_cart_success", "se_add_cart_cnt"), new Pair("order_submit_success", "se_order_submit_cnt"));
                    public static final Map<String, String> d = MapsKt__MapsKt.mapOf(new Pair("like_cancel", "se_video_like_cnt"), new Pair("follow_cancel", "se_follow_cnt"), new Pair("cancel_favourite_video", "se_favourite_cnt"));

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set) b, (Iterable) c.keySet()), (Iterable) d.keySet());
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C134U c134u = C134U.LIZIZ;
                        c134u.getClass();
                        if (!C134U.LIZJ) {
                        }
                        String str = c.get(event);
                        if (str != null) {
                            c134u.LIZ(str, Float.valueOf(1.0f), false);
                        }
                        String str2 = d.get(event);
                        if (str2 != null) {
                            c134u.LIZ(str2, Float.valueOf(-1.0f), false);
                        }
                        if (!b.contains(event)) {
                            return;
                        }
                        String str3 = "";
                        switch (event.hashCode()) {
                            case -1617968008:
                                if (event.equals("video_play")) {
                                    String strLJIIIZ = params.LJIIIZ("enter_from");
                                    if (strLJIIIZ != null) {
                                        str3 = strLJIIIZ;
                                    }
                                    int iHashCode = str3.hashCode();
                                    if (iHashCode != -1289597002) {
                                        if (iHashCode != -1271119582) {
                                            if (iHashCode == 809483594 && str3.equals("others_homepage")) {
                                                c134u.LIZ("se_others_detail_vv_cnt", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                        } else if (str3.equals("homepage_follow")) {
                                            c134u.LIZ("se_follow_tab_vv_cnt", Float.valueOf(1.0f), false);
                                            break;
                                        }
                                    } else if (str3.equals("homepage_familiar")) {
                                        c134u.LIZ("se_friend_tab_vv_cnt", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case -1477426632:
                                if (event.equals("homepage_tab_stay_time")) {
                                    String strLJIIIZ2 = params.LJIIIZ("tab_id");
                                    if (strLJIIIZ2 != null) {
                                        str3 = strLJIIIZ2;
                                    }
                                    long jLJII = params.LJII("duration");
                                    switch (str3.hashCode()) {
                                        case -1763074219:
                                            if (str3.equals("homepage_mediumvideo")) {
                                                c134u.LIZ("se_mediumvideo_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -1619900752:
                                            if (str3.equals("homepage_tablive")) {
                                                c134u.LIZ("se_tablive_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -1289597002:
                                            if (str3.equals("homepage_familiar")) {
                                                c134u.LIZ("se_familiar_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -1271119582:
                                            if (str3.equals("homepage_follow")) {
                                                c134u.LIZ("se_follow_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -1051643920:
                                            if (str3.equals("homepage_nearby")) {
                                                c134u.LIZ("se_nearby_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -873489584:
                                            if (str3.equals("homepage_pad_hot")) {
                                                c134u.LIZ("se_padhot_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case -376425896:
                                            if (str3.equals("homepage_profile")) {
                                                c134u.LIZ("se_profile_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case 226429261:
                                            if (str3.equals("homepage_groupon")) {
                                                c134u.LIZ("se_groupon_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case 625896011:
                                            if (str3.equals("homepage_hangout")) {
                                                c134u.LIZ("se_hangout_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case 910603205:
                                            if (str3.equals("homepage_mall")) {
                                                c134u.LIZ("se_mall_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case 1491203484:
                                            if (str3.equals("homepage_notification")) {
                                                c134u.LIZ("se_notification_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                        case 1691937916:
                                            if (str3.equals("homepage_hot")) {
                                                c134u.LIZ("se_hot_staytime", Long.valueOf(jLJII), true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                                break;
                            case -1115849514:
                                if (event.equals("livesdk_live_duration")) {
                                    long jLJII2 = params.LJII("duration");
                                    c134u.LIZ("se_live_inner_duration", Long.valueOf(jLJII2), true);
                                    if (params.LJFF("is_ecom_live") == 1) {
                                        c134u.LIZ("se_ecom_live_duration", Long.valueOf(jLJII2), true);
                                    }
                                    if (params.LJFF("if_life") == 1) {
                                        c134u.LIZ("se_life_live_duration", Long.valueOf(jLJII2), true);
                                        break;
                                    }
                                }
                                break;
                            case -745511048:
                                if (event.equals("graphic_playtime")) {
                                    c134u.LIZ("se_graphic_duration", Long.valueOf(params.LJII("duration")), true);
                                    break;
                                }
                                break;
                            case -399362275:
                                if (event.equals("enter_personal_tab")) {
                                    String strLJIIIZ3 = params.LJIIIZ("tab_name");
                                    if (strLJIIIZ3 != null) {
                                        str3 = strLJIIIZ3;
                                    }
                                    int iHashCode2 = str3.hashCode();
                                    if (iHashCode2 != -1741312354) {
                                        if (iHashCode2 != 3321751) {
                                            if (iHashCode2 == 1955610360 && str3.equals("privacy_album")) {
                                                c134u.LIZ("se_personal_privacy", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                        } else if (str3.equals("like")) {
                                            c134u.LIZ("se_personal_like", Float.valueOf(1.0f), false);
                                            break;
                                        }
                                    } else if (str3.equals("collection")) {
                                        c134u.LIZ("se_personal_collection", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case -74476671:
                                if (event.equals("livesdk_live_window_duration")) {
                                    c134u.LIZ("se_live_window_duration", Long.valueOf(params.LJII("duration")), true);
                                    break;
                                }
                                break;
                            case 200932120:
                                if (event.equals("close_comment")) {
                                    c134u.LIZ("se_comment_duration", Long.valueOf(params.LJII("duration")), true);
                                    break;
                                }
                                break;
                            case 1499179894:
                                if (event.equals("livesdk_live_play")) {
                                    if (params.LJFF("is_ecom_live") == 1) {
                                        c134u.LIZ("se_ecom_live_cnt", Float.valueOf(1.0f), false);
                                    }
                                    if (params.LJFF("if_life") == 1) {
                                        c134u.LIZ("se_life_live_cnt", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                C134U.LIZLLL = C199923134c.LIZ();
                C134U.LJ = C199923134c.LIZIZ();
                C134V.LIZJ();
                C134U.LJFF = (int) C134V.LIZ;
                C134U.LJI = C1256610ihE.LIZLLL();
                if (Build.VERSION.SDK_INT >= 30 && (applicationExitInfoLIZJ = C1256610ihE.LIZJ()) != null) {
                    jCurrentTimeMillis = System.currentTimeMillis() - applicationExitInfoLIZJ.getTimestamp();
                } else {
                    jCurrentTimeMillis = 0;
                }
                C134U.LJII = jCurrentTimeMillis;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_background", b);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background")) {
            long j = 0;
            if (AppMonitor.INSTANCE.isAppBackground()) {
                C134U.LIZIZ.LIZ("se_enter_background", Float.valueOf(1.0f), false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C134U.LJIIIZ = jCurrentTimeMillis;
                long j2 = C134U.LJIIIIZZ;
                long j3 = jCurrentTimeMillis - j2;
                if (j2 != 0 && j3 >= 0) {
                    j = j3;
                }
                C134U.LJIIJ += j;
                C134U.LJI = -1;
                return;
            }
            C134U c134u = C134U.LIZIZ;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            c134u.getClass();
            C134U.LJIIIIZZ = jCurrentTimeMillis2;
            C134U.LJII = jCurrentTimeMillis2 - C134U.LJIIIZ;
            if (C134U.LJIIIZ == 0 || C134U.LJII < 0) {
                C134U.LJII = 0L;
            }
            C134U.LJIIJJI += C134U.LJII;
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureSessionTypeConfig fTypeSession;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeSession = features.getFTypeSession()) == null || !fTypeSession.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        mapLIZLLL.put("se_last_start_type", Integer.valueOf(C134W.LIZ.getBootInfo().getBootType()));
        C134U.LIZIZ.getClass();
        mapLIZLLL.put("se_last_exit_reason", Integer.valueOf(C134U.LJI));
        mapLIZLLL.put("se_last_exit_gap", Long.valueOf(C134U.LJII));
        if (System.currentTimeMillis() - C134U.LJIIIIZZ >= 0) {
            mapLIZLLL.put("se_foreground_staytime", Long.valueOf((C134U.LJIIJ + System.currentTimeMillis()) - C134U.LJIIIIZZ));
        } else {
            mapLIZLLL.put("se_foreground_staytime", Long.valueOf(C134U.LJIIJ));
        }
        mapLIZLLL.put("se_background_staytime", Long.valueOf(C134U.LJIIJJI));
        C134V.LIZJ();
        mapLIZLLL.put("se_memory_change", Integer.valueOf(((int) C134V.LIZ) - C134U.LJFF));
        mapLIZLLL.put("se_battery_pct_change", Integer.valueOf(C199923134c.LIZ() - C134U.LIZLLL));
        mapLIZLLL.put("se_battery_temp_change", Float.valueOf(C199923134c.LIZIZ() - C134U.LJ));
        for (String str : C13BL.LIZ) {
            mapLIZLLL.put(str, Integer.valueOf(C19948712ug.LJ(C134U.LIZIZ, str, 0)));
        }
        for (String str2 : C13BL.LIZIZ) {
            mapLIZLLL.put(str2, Long.valueOf(C19948712ug.LJIIIIZZ(C134U.LIZIZ, str2, 0L)));
        }
    }
}
