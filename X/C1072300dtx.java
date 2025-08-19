package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheAddMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.utils.DownloadVideoMonitor$mobDownload$6;
import com.ss.android.ugc.aweme.share.utils.DownloadVideoMonitor$mobDownload$8;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072300dtx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        String uid;
        if (aweme.getAuthor() != null) {
            String curUserId = AccountProxyService.get().userService().getCurUserId();
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (TextUtils.equals(curUserId, uid)) {
                return "self";
            }
            return "other";
        }
        return "other";
    }

    @JvmStatic
    public static final void LIZIZ(int i, Aweme aweme, String str, String downloadMethod, String str2, Map map) {
        String str3;
        String str4;
        String str5;
        int iIntValue;
        int iIntValue2;
        int followStatus;
        String str6;
        Object objLIZJ;
        Object objLIZJ2;
        Object objLIZJ3;
        Object objLIZJ4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("download_type", LIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("download_method", downloadMethod);
        ArrayList<String> arrayList = C778070UXi.LIZ;
        int length = 0;
        eventMapBuilderNewBuilder.appendParam("retry_time", 0);
        eventMapBuilderNewBuilder.appendParam("compilation_id", aweme.getMixId());
        eventMapBuilderNewBuilder.appendParam("impr_type", C16EO.LJIIJ(aweme));
        eventMapBuilderNewBuilder.appendParam("is_reposted", 0);
        eventMapBuilderNewBuilder.appendParam("folder_id", aweme.getFolderId());
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        FeedParam feedParamLIZ = null;
        if (aweme.isStory()) {
            if (aweme.getAwemeType() == 0) {
                str3 = "fast_video";
            } else {
                str3 = "fast_photo";
            }
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("fast_type", str3);
        String str7 = "0";
        if (!aweme.isStory()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_story", str4);
        if (!C21629519e6.LJJL(aweme)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_new_story", str5);
        Integer num = aweme.isMultiContent;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", iIntValue);
        Integer num2 = aweme.categoryDa;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("category_da", iIntValue2);
        if (aweme.isFamiliar()) {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_familiar", str7);
        User author = aweme.getAuthor();
        if (author != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -1;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        eventMapBuilderNewBuilder.appendParam("download_check", i);
        if (Intrinsics.areEqual(LIZ(aweme), "self")) {
            eventMapBuilderNewBuilder.appendParam("is_watermarked_self", !C019B.LIZ() ? 1 : 0);
        }
        if (aweme.getRepostFromGroupId() != null || aweme.getRepostFromUserId() != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getRepostFromGroupId());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getRepostFromUserId());
            eventMapBuilderNewBuilder.appendParam("repost_from_group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("repost_from_user_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("is_reposted", 1);
        }
        if (C16EO.LJJJJIZL(str)) {
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        }
        if (!TextUtils.isEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("from_group_id", str2);
        }
        if (FeedCacheAddMob.LIZ()) {
            FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
            String aid = aweme.getAid();
            feedCacheLoader.getClass();
            eventMapBuilderNewBuilder.appendParam("is_from_feed_cache", FeedCacheLoader.LJIIJJI(aid) ? 1 : 0);
        }
        if (C1992607kX.LIZIZ().LIZJ(aweme.getAid())) {
            eventMapBuilderNewBuilder.appendParam("previous_page", "push");
            eventMapBuilderNewBuilder.appendParam("o_url", C1992607kX.LIZIZ().LIZ());
        }
        if (Intrinsics.areEqual(str, "related_video_page")) {
            LogPbBean logPbBean = new LogPbBean();
            logPbBean.setImprId(aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("log_pb", GsonUtil.toJson(logPbBean));
        }
        if (C21629519e6.LJJJIL(aweme)) {
            eventMapBuilderNewBuilder.appendParam("pic_cnt", C0G0D.LIZ(aweme.images).size());
            String desc = aweme.getDesc();
            if (desc != null) {
                length = desc.length();
            }
            eventMapBuilderNewBuilder.appendParam("text_length", length);
            try {
                SearchMergedLogData searchLogData = aweme.getSearchLogData();
                JSONObject jSONObject = new JSONObject();
                if (searchLogData == null) {
                    objLIZJ = null;
                } else {
                    objLIZJ = searchLogData.LIZJ("search_id");
                }
                jSONObject.put("search_id", objLIZJ);
                if (searchLogData == null) {
                    objLIZJ2 = null;
                } else {
                    objLIZJ2 = searchLogData.LIZJ("search_result_id");
                }
                jSONObject.put("search_result_id", objLIZJ2);
                if (searchLogData == null) {
                    objLIZJ3 = null;
                } else {
                    objLIZJ3 = searchLogData.LIZJ("search_keyword");
                }
                jSONObject.put("search_keyword", objLIZJ3);
                if (searchLogData == null) {
                    objLIZJ4 = null;
                } else {
                    objLIZJ4 = searchLogData.LIZJ("token_type");
                }
                jSONObject.put("token_type", objLIZJ4);
                eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.dow50", "mdow", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        eventMapBuilderNewBuilder.appendParam("is_video_close_friend_visible", C1ISK.LIZIZ.LJIIIIZZ(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme, "download", str, true);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam(new HashMap<>(CoCreatorUtils.LIZ(aweme)));
        SchoolService.INSTANCE.LJIJJ(aweme, str, new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 94));
        INearbyVideoMobHelper iNearbyVideoMobHelperLJIJJLI = C2401111IsM.LIZIZ.LJIJJLI();
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        iNearbyVideoMobHelperLJIJJLI.LIZIZ(aweme, str6, "download", new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 95));
        C21588319Ty c21588319Ty = C21588319Ty.LIZIZ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        c21588319Ty.LJFF(aweme, appMonitor.getCurrentActivity(), new DownloadVideoMonitor$mobDownload$6(eventMapBuilderNewBuilder));
        C2359731HIq c2359731HIq = C2359731HIq.LIZIZ;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity != null) {
            C1994307ko.b.getClass();
            feedParamLIZ = C562730LvQ.LIZ(currentActivity);
        }
        c2359731HIq.LJIIL(aweme, feedParamLIZ, new DownloadVideoMonitor$mobDownload$8(eventMapBuilderNewBuilder));
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(appMonitor.getCurrentActivity(), str, aweme.getAid()), CollectionsKt__CollectionsKt.emptyList());
        ShareDependService.LIZ.getClass();
        C1081320e8V.LIZ().LJJJ(aweme, eventMapBuilderNewBuilder);
    }
}
