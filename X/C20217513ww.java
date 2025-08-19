package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217513ww {
    public static FollowFeedList LIZLLL;
    public static List<? extends FollowFeed> LJIIJ;
    public static List<C408310Fsw> LJIIJJI;
    public static final C20217513ww LIZ = new C20217513ww();
    public static final Keva LIZIZ = Keva.getRepo("follow_feed_local_cache_manager");
    public static final LinkedHashMap<String, String> LIZJ = new LinkedHashMap<>();
    public static long LJ = -1;
    public static final HashSet<String> LJFF = new HashSet<>();
    public static long LJI = -1;
    public static int LJII = ((Number) FollowFeedFakeRefresh.LJ.getValue()).intValue();
    public static double LJIIIIZZ = ((Number) FollowFeedFakeRefresh.LJFF.getValue()).doubleValue();
    public static final double LJIIIZ = ((Number) FollowFeedFakeRefresh.LJI.getValue()).doubleValue();

    public static boolean LIZIZ() {
        if (FollowFeedFakeRefresh.LIZIZ() && System.currentTimeMillis() - LJI > LJIIIZ * 60000) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        List<FollowFeed> items;
        FollowFeedList followFeedList = LIZLLL;
        if (followFeedList != null) {
            items = followFeedList.getItems();
        } else {
            items = null;
        }
        if (items == null || items.isEmpty() || System.currentTimeMillis() - LJ > LJII * 60000) {
            return false;
        }
        return true;
    }

    static {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.13wy
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "FollowFeedLocalCacheManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C20217513ww.LIZ.getClass();
                C20217513ww.LIZLLL(null, 0L);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C20217513ww.LIZ.getClass();
                C20217513ww.LIZLLL(null, 0L);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C20217513ww.LIZ.getClass();
                C20217513ww.LIZLLL(null, 0L);
            }
        });
    }

    public final FollowFeedList LIZ(int i) {
        boolean zLIZIZ;
        FollowFeedList followFeedList;
        List<FollowFeed> items;
        C1024430cek lastViewData;
        String aid;
        Aweme aweme;
        Lazy lazy = FollowFeedFakeRefresh.LIZ;
        int i2 = 0;
        if (!LIZJ()) {
            zLIZIZ = false;
        } else if (i == 1) {
            zLIZIZ = LIZIZ();
        } else {
            zLIZIZ = true;
        }
        Integer numValueOf = null;
        if (zLIZIZ && (followFeedList = LIZLLL) != null && (items = followFeedList.getItems()) != null) {
            Iterator<FollowFeed> it = items.iterator();
            boolean z = false;
            while (it.hasNext()) {
                FollowFeed next = it.next();
                if (next != null && (aweme = next.getAweme()) != null) {
                    HashSet<String> hashSet = LJFF;
                    if (CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid()) || hashSet.contains(aweme.getStoryWrappedAwemeId()) || aweme.getAwemeType() == 5001 || ((aweme.isLifeSpuCard() && !LIZIZ()) || (!next.isFromSort() && System.currentTimeMillis() - LJ > LJIIIIZZ * 60000))) {
                    }
                }
                it.remove();
                Aweme aweme2 = next.getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    LinkedHashMap<String, String> linkedHashMap = LIZJ;
                    if (linkedHashMap.containsKey(aid)) {
                        linkedHashMap.remove(aid);
                        z = true;
                    }
                }
            }
            if (items.size() < ((Number) FollowFeedFakeRefresh.LJII.getValue()).intValue()) {
                getClass();
                LIZLLL(null, 0L);
                return null;
            }
            if (z) {
                LinkedHashMap<String, String> linkedHashMap2 = LIZJ;
                if (!linkedHashMap2.isEmpty()) {
                    Keva keva = LIZIZ;
                    keva.storeString("persist_cache", linkedHashMap2.values().toString());
                    keva.storeLong("persist_cache_time", LJ);
                }
            }
            FollowFeedList followFeedList2 = LIZLLL;
            if (followFeedList2 != null && (lastViewData = followFeedList2.getLastViewData()) != null) {
                Iterator<FollowFeed> it2 = items.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().isFromSort()) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                lastViewData.LJII(i2);
            }
            FollowFeedList followFeedList3 = LIZLLL;
            if (followFeedList3 != null) {
                followFeedList3.setLevel(1);
            }
            FollowFeedList followFeedList4 = LIZLLL;
            if (followFeedList4 != null) {
                if (i == 1) {
                    try {
                        Thread.sleep(((Number) FollowFeedFakeRefresh.LJIIIIZZ.getValue()).longValue());
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.ca.loc8.fol54", "gca", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("feed_type", followFeedList4.getFeedType());
                List<FollowFeed> items2 = followFeedList4.getItems();
                if (items2 != null) {
                    numValueOf = Integer.valueOf(items2.size());
                }
                eventMapBuilderNewBuilder.appendParam("refresh_count", numValueOf);
                eventMapBuilderNewBuilder.appendParam("refresh_type", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_by_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.cache.localcache.FollowFeedLocalCacheManager", "com.ss.android.ugc.aweme.follow.cache.localcache.FollowFeedLocalCacheManager", "getCache", "(I)Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedList;", "0");
                CrashlyticsWrapper.log("FollowFeedLocalCacheManager", "follow feed manual refresh by local cache");
                return followFeedList4;
            }
        }
        return null;
    }

    public static void LIZLLL(FollowFeedList followFeedList, long j) {
        List<FollowFeed> items;
        String aid;
        int itemType;
        LIZLLL = followFeedList;
        LJ = j;
        if (FollowFeedFakeRefresh.LIZ()) {
            Keva keva = LIZIZ;
            keva.storeString("persist_cache", null);
            keva.storeLong("persist_cache_time", 0L);
            FollowFeedList followFeedList2 = LIZLLL;
            if (followFeedList2 != null && (items = followFeedList2.getItems()) != null) {
                for (FollowFeed followFeed : items) {
                    Aweme aweme = followFeed.getAweme();
                    if (aweme != null && (aid = aweme.getAid()) != null && !LJFF.contains(aid) && ((itemType = followFeed.getItemType()) == 0 || itemType == 1)) {
                        LIZJ.put(aid, GsonUtil.toJson(new C408310Fsw(aid, itemType, null)));
                    }
                }
            }
            LinkedHashMap<String, String> linkedHashMap = LIZJ;
            if (true ^ linkedHashMap.isEmpty()) {
                Keva keva2 = LIZIZ;
                keva2.storeString("persist_cache", linkedHashMap.values().toString());
                keva2.storeLong("persist_cache_time", LJ);
            }
        }
    }
}
