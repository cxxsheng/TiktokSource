package X;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.api.RealApi;
import com.ss.android.ugc.aweme.profile.experiment.ProfileStatisSwitchSettings;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262451DaC {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final RealApi LJFF;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = CommonConstants.LIZIZ;
        sb.append(str);
        sb.append("/aweme/v1/aweme/post/");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/aweme/v1/aweme/favorite/");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("/aweme/v1/aweme/listcollection/");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("/aweme/v1/private/aweme/");
        LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("/aweme/v1/filter/post/");
        LJ = StringBuilderCache.release(sb5);
        LJFF = (RealApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str).create(RealApi.class);
    }

    public static FeedItemList LIZIZ(C2262601DaR c2262601DaR) {
        String strRelease;
        C1292900jdl c1292900jdl = new C1292900jdl();
        C1440650nU4 c1440650nU4 = new C1440650nU4(LIZIZ);
        FeedItemList feedItemList = c2262601DaR.LJFF;
        if (feedItemList != null) {
            c1440650nU4.LIZIZ("invalid_item_count", feedItemList.getInvalidItemCount());
            c1440650nU4.LIZIZ("is_hiding_invalid_item", c2262601DaR.LJFF.getHidingInvalidItem());
            c1440650nU4.LIZIZ("hotsoon_filtered_count", c2262601DaR.LJFF.getHotsoonFilteredCount());
            c1440650nU4.LIZIZ("hotsoon_has_more", c2262601DaR.LJFF.getHotsoonHasMore());
        }
        if (TextUtils.isEmpty(c2262601DaR.LIZJ)) {
            c1440650nU4.LIZLLL("user_id", c2262601DaR.LIZIZ);
        } else {
            c1440650nU4.LIZLLL("sec_user_id", c2262601DaR.LIZJ);
        }
        if (!C10RI.LJIIZILJ(c2262601DaR.LIZIZ, c2262601DaR.LIZJ)) {
            c1440650nU4.LIZIZ("is_other", 1);
        }
        c1440650nU4.LIZJ("max_cursor", c2262601DaR.LIZLLL);
        c1440650nU4.LIZIZ("count", c2262601DaR.LJ);
        c1440650nU4.LIZIZ("is_order_flow", FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL());
        c1440650nU4.LIZIZ("location_permission", SimpleLocationHelper.isLocationEnabled() ? 1 : 0);
        c1440650nU4.LIZLLL("collects_id", c2262601DaR.LJIIL);
        c1440650nU4.LIZIZ("familiar_collects", c2262601DaR.LJIILIIL);
        IRelatedVideoService.CC.get().LJJIJIL();
        if (C21571819Np.LIZ.LJII() && "homepage_fav".equals(c2262601DaR.LJIIIZ)) {
            c1440650nU4.LIZIZ("need_lvideo", 1);
        }
        if (C3122012v.LIZ) {
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            String strRelease2 = "";
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append("_");
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            }
            c1440650nU4.LIZLLL("user_avatar_shrink", strRelease);
            if (iArrLIZ2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append("_");
                sb2.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb2);
            }
            c1440650nU4.LIZLLL("video_cover_shrink", strRelease2);
        }
        c1440650nU4.LIZIZ("exp_optimize", 1);
        FeedItemList feedItemList2 = (FeedItemList) Api.LIZLLL(c1440650nU4.LJ(), FeedItemList.class, null, c1292900jdl, null);
        LIZJ(feedItemList2, c1292900jdl);
        Task.call(new CallableC566620M4b(2, feedItemList2, c2262601DaR.LIZIZ), MobClickHelper.getExecutorService());
        return feedItemList2;
    }

    public static FeedItemList LIZ(C2262601DaR c2262601DaR) throws JSONException {
        String str;
        int i;
        long jCurrentTimeMillis;
        char c;
        String strRelease;
        String strRelease2;
        String strRelease3;
        if (c2262601DaR != null) {
            C1292900jdl c1292900jdl = new C1292900jdl();
            int i2 = c2262601DaR.LJIILJJIL;
            if (i2 != 3 && i2 != 6) {
                int i3 = c2262601DaR.LIZ;
                if (i3 != 0) {
                    if (i3 != 10) {
                        if (i3 != 16) {
                            str = LIZIZ;
                        } else {
                            str = LIZJ;
                        }
                    } else {
                        str = LIZLLL;
                    }
                } else {
                    str = LIZ;
                }
            } else {
                str = LJ;
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4(str);
            String strRelease4 = "";
            if (c2262601DaR.LIZ == 0) {
                c1440650nU4.LIZIZ("publish_video_strategy_type", C815490Vs8.LIZ());
                c1440650nU4.LIZIZ("source", 0);
                int[] iArrLIZ = C10K4.LIZ(101);
                int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
                if (iArrLIZ == null) {
                    strRelease2 = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iArrLIZ[0]);
                    sb.append("_");
                    sb.append(iArrLIZ[1]);
                    strRelease2 = StringBuilderCache.release(sb);
                }
                c1440650nU4.LIZLLL("user_avatar_shrink", strRelease2);
                if (iArrLIZ2 == null) {
                    strRelease3 = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iArrLIZ2[0]);
                    sb2.append("_");
                    sb2.append(iArrLIZ2[1]);
                    strRelease3 = StringBuilderCache.release(sb2);
                }
                c1440650nU4.LIZLLL("video_cover_shrink", strRelease3);
                int i4 = c2262601DaR.LJIILJJIL;
                if (i4 != 0) {
                    c1440650nU4.LIZIZ("filter_type", i4);
                }
                if (!C10RI.LJIIZILJ(c2262601DaR.LIZIZ, c2262601DaR.LIZJ)) {
                    c1440650nU4.LIZIZ("is_other", 1);
                }
                if (c2262601DaR.LJIJI) {
                    c1440650nU4.LIZLLL("is_smart_load", ProfileManager.VERSION);
                }
                c1440650nU4.LIZLLL("need_unread_notice_info", ProfileManager.VERSION);
                if (((Number) ProfileStatisSwitchSettings.LIZ.getValue()).intValue() == 1) {
                    Integer num = c2262601DaR.LJIJJ;
                    if (num != null) {
                        c1440650nU4.LIZIZ("statis_aweme_count", num.intValue());
                    }
                    Long l = c2262601DaR.LJIJJLI;
                    if (l != null) {
                        c1440650nU4.LIZJ("statis_total_favorited", l.longValue());
                    }
                    Integer num2 = c2262601DaR.LJIL;
                    if (num2 != null) {
                        c1440650nU4.LIZIZ("current_page", num2.intValue() + 1);
                    }
                    Long l2 = c2262601DaR.LJJ;
                    if (l2 != null) {
                        c1440650nU4.LIZJ("total_favorited", l2.longValue());
                    }
                    Integer num3 = c2262601DaR.LJJI;
                    if (num3 != null) {
                        c1440650nU4.LIZIZ("aweme_count", num3.intValue());
                    }
                }
            }
            if (C3122012v.LIZ && c2262601DaR.LIZ == 16) {
                int[] iArrLIZ3 = C10K4.LIZ(101);
                int[] iArrLIZ4 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
                if (iArrLIZ3 == null) {
                    strRelease = "";
                    c = 0;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    c = 0;
                    sb3.append(iArrLIZ3[0]);
                    sb3.append("_");
                    sb3.append(iArrLIZ3[1]);
                    strRelease = StringBuilderCache.release(sb3);
                }
                c1440650nU4.LIZLLL("user_avatar_shrink", strRelease);
                if (iArrLIZ4 != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(iArrLIZ4[c]);
                    sb4.append("_");
                    sb4.append(iArrLIZ4[1]);
                    strRelease4 = StringBuilderCache.release(sb4);
                }
                c1440650nU4.LIZLLL("video_cover_shrink", strRelease4);
            }
            c1440650nU4.LIZLLL("need_time_list", "0");
            if (c2262601DaR.LIZ == 16) {
                c1440650nU4.LIZJ("cursor", c2262601DaR.LIZLLL);
                c1440650nU4.LIZLLL("user_id", c2262601DaR.LIZIZ);
                c1440650nU4.LIZLLL("sec_user_id", c2262601DaR.LIZJ);
            } else {
                c1440650nU4.LIZJ("max_cursor", c2262601DaR.LIZLLL);
            }
            if (c2262601DaR.LIZ == 10) {
                c1440650nU4.LIZLLL("user_id", AccountProxyService.userService().getCurUserId());
                c1440650nU4.LIZLLL("sec_user_id", AccountProxyService.userService().getCurSecUserId());
                if (c2262601DaR.LJIJ) {
                    c1440650nU4.LIZIZ("backup_request", 1);
                }
            } else if (TextUtils.isEmpty(c2262601DaR.LIZJ)) {
                c1440650nU4.LIZLLL("user_id", c2262601DaR.LIZIZ);
            } else {
                c1440650nU4.LIZLLL("sec_user_id", c2262601DaR.LIZJ);
            }
            c1440650nU4.LIZIZ("count", c2262601DaR.LJ);
            c1440650nU4.LIZIZ("show_live_replay_strategy", C1233740i6L.LIZ());
            c1440650nU4.LIZIZ("is_order_flow", FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL());
            if ("general_search".equals(c2262601DaR.LJIIIZ)) {
                i = 3;
            } else if ("following".equals(c2262601DaR.LJIIIZ)) {
                i = 6;
            } else if ("co_creator_panel".equals(c2262601DaR.LJIIIZ)) {
                i = 11;
            } else {
                i = 2;
            }
            c1440650nU4.LIZIZ("page_from", i);
            c1440650nU4.LIZIZ("location_permission", SimpleLocationHelper.isLocationEnabled() ? 1 : 0);
            c1440650nU4.LIZLLL("collects_id", c2262601DaR.LJIIL);
            c1440650nU4.LIZIZ("familiar_collects", c2262601DaR.LJIILIIL);
            String str2 = c2262601DaR.LJI;
            if (str2 != null) {
                c1440650nU4.LIZLLL("locate_item_id", str2);
                if (c2262601DaR.LJIIIIZZ) {
                    c1440650nU4.LIZLLL("locate_query", Boolean.TRUE.toString());
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                if (c2262601DaR.LJIILLIIL == 1 && !C10RI.LJIIZILJ(c2262601DaR.LIZIZ, c2262601DaR.LIZJ)) {
                    c1440650nU4.LIZLLL("ad_itemid", c2262601DaR.LJI);
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            long j = c2262601DaR.LJIIJ;
            if (j >= 0) {
                c1440650nU4.LIZJ("forward_anchor_cursor", j);
            }
            long j2 = c2262601DaR.LJIIJJI;
            if (j2 >= 0) {
                c1440650nU4.LIZJ("forward_end_cursor", j2);
            }
            long j3 = c2262601DaR.LJII;
            if (j3 >= 0) {
                c1440650nU4.LIZJ("locate_item_cursor", j3);
            }
            c1440650nU4.LIZLLL("page_scene", c2262601DaR.LJIIZILJ);
            if (c2262601DaR.LJJIFFI) {
                c1440650nU4.LIZLLL("is_preload", ProfileManager.VERSION);
            }
            if (c2262601DaR.LIZ == 0) {
                c1440650nU4.LIZIZ("post_serial_strategy", 0);
            }
            FeedItemList feedItemList = (FeedItemList) Api.LJ(c1440650nU4.LJ(), FeedItemList.class, null, c1292900jdl);
            int size = feedItemList.size();
            if (jCurrentTimeMillis > 0) {
                try {
                    C1285320jRX c1285320jRX = new C1285320jRX();
                    c1285320jRX.LIZ = "profile_just_watched_load";
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    jSONObject.put("count", size);
                    c1285320jRX.LIZLLL = jSONObject;
                    ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.awe60", "molomor", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LIZJ(feedItemList, c1292900jdl);
            Task.call(new CallableC566620M4b(c2262601DaR.LIZ, feedItemList, c2262601DaR.LIZIZ), MobClickHelper.getExecutorService());
            C0M4Z.LIZ.getClass();
            C0M4Z.LIZ(feedItemList);
            C566680M4h.LIZ(feedItemList, c2262601DaR.LIZIZ);
            return feedItemList;
        }
        throw new RuntimeException("参数错误");
    }

    public static void LIZJ(FeedItemList feedItemList, C1292900jdl c1292900jdl) {
        C1A6Y[] c1a6yArrLIZIZ;
        if (feedItemList == null) {
            return;
        }
        if (!TextUtils.isEmpty("X-TT-LOGID") && (c1a6yArrLIZIZ = c1292900jdl.LIZIZ()) != null) {
            for (C1A6Y c1a6y : c1a6yArrLIZIZ) {
                if ("X-TT-LOGID".equalsIgnoreCase(c1a6y.getName())) {
                    feedItemList.setRequestId(c1a6y.getValue());
                    return;
                }
            }
        }
        if (feedItemList.getLogPb() != null) {
            feedItemList.setRequestId(feedItemList.getLogPb().getImprId());
        }
    }
}
