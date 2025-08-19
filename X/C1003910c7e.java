package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.MaxSizeLinkedHashMap;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedLifeListSetting;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBean;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBeans;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003910c7e {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final Keva LIZIZ;
    public static MaxSizeLinkedHashMap<String, Long> LIZJ;
    public static final CopyOnWriteArrayList<String> LIZLLL;

    static {
        NearbyFeedLifeRankBeans nearbyFeedLifeRankBeans;
        boolean z;
        Keva repo = Keva.getRepo("nearby_life_bar_frequency");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        LIZJ = new MaxSizeLinkedHashMap<>(CameraPositionSearchWaitTime.DEFAULT, 10);
        LIZLLL = new CopyOnWriteArrayList<>();
        synchronized (LIZJ) {
            try {
                Object objFromJson = C09E0.LIZ().fromJson(repo.getString("key_feed_bar_not_click_list", ""), NearbyFeedLifeRankBeans.class);
                Intrinsics.checkNotNull(objFromJson);
                nearbyFeedLifeRankBeans = (NearbyFeedLifeRankBeans) objFromJson;
                z = false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.fre3.nea148", "inmynot1clcar3", "java/lang/Throwable", ProfileManager.VERSION);
                nearbyFeedLifeRankBeans = new NearbyFeedLifeRankBeans(CollectionsKt__CollectionsKt.emptyList());
                z = true;
            }
            MaxSizeLinkedHashMap<String, Long> maxSizeLinkedHashMap = new MaxSizeLinkedHashMap<>(CameraPositionSearchWaitTime.DEFAULT, 10);
            for (NearbyFeedLifeRankBean nearbyFeedLifeRankBean : nearbyFeedLifeRankBeans.getBeans()) {
                if (C1042450d7o.LIZLLL(NearbyFeedLifeListSetting.LIZ().LIZJ(), nearbyFeedLifeRankBean.getDate())) {
                    maxSizeLinkedHashMap.put(nearbyFeedLifeRankBean.getRankCode(), Long.valueOf(nearbyFeedLifeRankBean.getDate()));
                } else {
                    z = true;
                }
            }
            LIZJ = maxSizeLinkedHashMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMyNotClickCards: ");
            sb.append(LIZJ);
            StringBuilderCache.release(sb);
        }
        if (z) {
            Schedulers.io().scheduleDirect(RunnableC1003930c7g.a);
        }
    }
}
