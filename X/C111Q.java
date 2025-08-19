package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.following.model.FollowingCleanResp;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.111Q, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C111Q {
    public static final Keva LIZ = Keva.getRepo("FollowingListCacheRepo");
    public static final String LIZIZ = "following_list_key";
    public static final String LIZJ = "following_list_time_key";
    public static final String LIZLLL = "following_group_key";
    public static final String LJ = "following_group_time_key";
    public static final String LJFF = "following_clean_key";
    public static final String LJI = "following_clean_time_key";
    public static WeakReference<Activity> LJII;
    public static boolean LJIIIIZZ;
    public static FollowingItemList LJIIIZ;
    public static QueryFollowingGroupListResponse LJIIJ;
    public static FollowingCleanResp LJIIJJI;

    public static void LJIIIIZZ() {
        Activity activity;
        WeakReference<Activity> weakReference = LJII;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            ImageView imageView = (ImageView) activity.findViewById(R.id.uoe);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) activity.findViewById(R.id.jfh);
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
        }
    }

    public static FollowingCleanResp LIZIZ() {
        FollowingCleanResp followingCleanResp = null;
        if (C19465710yy.LIZ()) {
            Keva keva = LIZ;
            if (Math.abs(System.currentTimeMillis() - keva.getLong(C03OY.LIZIZ(LJI), System.currentTimeMillis())) >= C00DS.LIZ) {
                return null;
            }
            if (C157100cA.LIZ && LJIIJJI != null) {
                CrashlyticsWrapper.log("FollowingListCache", "get cache data for getCleanData");
                return LJIIJJI;
            }
            try {
                followingCleanResp = (FollowingCleanResp) GsonUtil.fromJson(keva.getString(C03OY.LIZIZ(LJFF), ""), FollowingCleanResp.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ca.fol13", "gcle1d", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (C157100cA.LIZ) {
                CrashlyticsWrapper.log("FollowingListCache", "use cache data for getCleanData");
                LJIIJJI = followingCleanResp;
            }
        }
        return followingCleanResp;
    }

    public static QueryFollowingGroupListResponse LIZLLL() {
        QueryFollowingGroupListResponse queryFollowingGroupListResponse = null;
        if (C19465710yy.LIZ()) {
            Keva keva = LIZ;
            if (Math.abs(System.currentTimeMillis() - keva.getLong(C03OY.LIZIZ(LJ), System.currentTimeMillis())) >= C00DS.LIZ) {
                return null;
            }
            if (C157100cA.LIZ && LJIIJ != null) {
                CrashlyticsWrapper.log("FollowingListCache", "use cache data for getGroupData");
                return LJIIJ;
            }
            try {
                queryFollowingGroupListResponse = (QueryFollowingGroupListResponse) GsonUtil.fromJson(keva.getString(C03OY.LIZIZ(LIZLLL), ""), QueryFollowingGroupListResponse.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ca.fol13", "ggrd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (C157100cA.LIZ) {
                CrashlyticsWrapper.log("FollowingListCache", "set cache data for getGroupData");
                LJIIJ = queryFollowingGroupListResponse;
            }
        }
        return queryFollowingGroupListResponse;
    }

    public static FollowingItemList LIZJ() {
        List<User> items;
        FollowingItemList followingItemList = null;
        if (C19465710yy.LIZ()) {
            Keva keva = LIZ;
            if (Math.abs(System.currentTimeMillis() - keva.getLong(C03OY.LIZIZ(LIZJ), System.currentTimeMillis())) < C00DS.LIZ) {
                if (C157100cA.LIZ && LJIIIZ != null) {
                    CrashlyticsWrapper.log("FollowingListCache", "use cache data for getFollowingListData");
                    return LJIIIZ;
                }
                try {
                    followingItemList = (FollowingItemList) GsonUtil.fromJson(keva.getString(C03OY.LIZIZ(LIZIZ), ""), FollowingItemList.class);
                    if (followingItemList != null && (items = followingItemList.getItems()) != null) {
                        Iterator<T> it = items.iterator();
                        while (it.hasNext()) {
                            ((User) it.next()).isCache = true;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ca.fol13", "gfol3lid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (C157100cA.LIZ) {
                    LJIIIZ = followingItemList;
                    CrashlyticsWrapper.log("FollowingListCache", "set cache data for getFollowingListData");
                }
            }
        }
        return followingItemList;
    }

    public static void LJFF(FollowingCleanResp followingCleanResp) {
        if (C19465710yy.LIZ()) {
            String json = GsonUtil.toJson(followingCleanResp);
            Keva keva = LIZ;
            keva.storeLong(C03OY.LIZIZ(LJI), System.currentTimeMillis());
            keva.storeString(C03OY.LIZIZ(LJFF), json);
            if (C157100cA.LIZ) {
                LJIIJJI = followingCleanResp;
            }
        }
    }

    public static void LJI(FollowingItemList followingItemList) {
        if (C19465710yy.LIZ()) {
            String json = GsonUtil.toJson(followingItemList);
            Keva keva = LIZ;
            keva.storeLong(C03OY.LIZIZ(LIZJ), System.currentTimeMillis());
            keva.storeString(C03OY.LIZIZ(LIZIZ), json);
        }
    }

    public static void LJII(QueryFollowingGroupListResponse queryFollowingGroupListResponse) {
        if (C19465710yy.LIZ()) {
            String json = GsonUtil.toJson(queryFollowingGroupListResponse);
            Keva keva = LIZ;
            keva.storeLong(C03OY.LIZIZ(LJ), System.currentTimeMillis());
            keva.storeString(C03OY.LIZIZ(LIZLLL), json);
            if (C157100cA.LIZ) {
                LJIIJ = queryFollowingGroupListResponse;
            }
        }
    }

    public static void LIZ(int i) {
        float fAbs;
        List<User> items;
        long j = LIZ.getLong(C03OY.LIZIZ(LIZJ), System.currentTimeMillis());
        FollowingItemList followingItemListLIZJ = LIZJ();
        if (followingItemListLIZJ != null && (items = followingItemListLIZJ.getItems()) != null && (!items.isEmpty())) {
            fAbs = -1.0f;
        } else {
            fAbs = Math.abs(System.currentTimeMillis() - j) / 3600000.0f;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cache_time", Float.valueOf(fAbs));
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clear_follow_list_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.cache.FollowingListCache", "com.ss.android.ugc.aweme.following.cache.FollowingListCache", "clearData", "(I)V", "0");
        LJIIIZ = null;
        LJI(null);
        LJII(null);
        LJFF(null);
    }

    public static void LJ(FollowingItemList followingItemList, boolean z) {
        int i;
        List<User> items;
        List<User> items2;
        String uid;
        List<User> items3;
        String uid2;
        if (!C19465710yy.LIZ()) {
            return;
        }
        long j = LIZ.getLong(C03OY.LIZIZ(LIZJ), System.currentTimeMillis());
        float fAbs = Math.abs(System.currentTimeMillis() - j) / 3600000.0f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (followingItemList != null && (items3 = followingItemList.getItems()) != null) {
            for (User user : items3) {
                if (user != null && (uid2 = user.getUid()) != null) {
                    linkedHashMap.put(uid2, Boolean.TRUE);
                }
            }
        }
        FollowingItemList followingItemListLIZJ = LIZJ();
        int i2 = 0;
        if (followingItemListLIZJ != null && (items = followingItemListLIZJ.getItems()) != null && (!items.isEmpty())) {
            if (Math.abs(System.currentTimeMillis() - j) < C00DS.LIZ) {
                i = 0;
            } else {
                i = 1;
            }
            if (followingItemListLIZJ != null && (items2 = followingItemListLIZJ.getItems()) != null && linkedHashMap.size() == items2.size()) {
                List<User> items4 = followingItemListLIZJ.getItems();
                if (items4 != null) {
                    for (User user2 : items4) {
                        if (user2 != null && (uid = user2.getUid()) != null && linkedHashMap.get(uid) == null) {
                            i2 = 1;
                        }
                    }
                }
            } else {
                i2 = 1;
            }
        } else {
            i2 = -1;
            i = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cache_time", Float.valueOf(fAbs));
        eventMapBuilderNewBuilder.appendParam("change_after_fresh", i2);
        eventMapBuilderNewBuilder.appendParam("cache_valid", i);
        eventMapBuilderNewBuilder.appendParam("response_type", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_list_cache_usage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.cache.FollowingListCache", "com.ss.android.ugc.aweme.following.cache.FollowingListCache", "mobCacheUsage", "(Lcom/ss/android/ugc/aweme/following/model/FollowingItemList;Z)V", "0");
    }
}
