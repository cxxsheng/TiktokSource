package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.MaxSizeLinkedHashMap;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedLifeListSetting;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedMultiPoiDetailCardConfigExperiment;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedPoiDetailCardSetting;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBean;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBeans;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0c7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003920c7f {
    public static final Keva LIZ;
    public static final ArrayList<String> LIZIZ;
    public static final ArrayList<String> LIZJ;
    public static final HashSet<String> LIZLLL;
    public static boolean LJ;
    public static long LJFF;
    public static final MaxSizeLinkedHashMap<String, Long> LJI;
    public static final ArrayList<String> LJII;
    public static final ArrayList<String> LJIIIIZZ;
    public static long LJIIIZ;
    public static boolean LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;
    public static final Map<String, Integer> LJIILIIL;
    public static Integer LJIILJJIL;
    public static Integer LJIILL;
    public static final ArrayList<String> LJIILLIIL;
    public static final ArrayList<String> LJIIZILJ;
    public static long LJIJ;
    public static boolean LJIJI;
    public static int LJIJJ;

    public static boolean LJI() {
        if (DateUtils.isSameDay(LJIJ)) {
            return LJIJI;
        }
        boolean zLJIIIIZZ = LJIIIIZZ();
        if (zLJIIIIZZ) {
            LJIJI = true;
            LJIJ = new Date().getTime();
        }
        return zLJIIIIZZ;
    }

    public static boolean LJII() {
        if (DateUtils.isSameDay(LJIIIZ)) {
            return LJIIJ;
        }
        boolean zLJIIIZ = LJIIIZ();
        if (zLJIIIZ) {
            LJIIJ = true;
            LJIIIZ = new Date().getTime();
        }
        return zLJIIIZ;
    }

    public static boolean LJIIJ() {
        if (LJ && !DateUtils.isSameDay(LJFF)) {
            LJ = false;
        }
        if (LJ || LIZ.getBoolean("key_is_quit", false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        int iIntValue;
        int iLIZLLL = NearbyFeedLifeListSetting.LIZ().LIZLLL();
        Integer num = C1003610c7A.LIZ.get("key_feed_card_cold_start_show_times");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= iLIZLLL || !C1003610c7A.LIZLLL(LIZ, "key_feed_card_natural_day_show_times", NearbyFeedLifeListSetting.LIZ().LJ())) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        int iLIZIZ = NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LIZIZ();
        int iLIZ = NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LIZ();
        int iLIZJ = NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LIZJ();
        int iLJ = NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LJ();
        Keva keva = LIZ;
        if (!C1003610c7A.LIZLLL(keva, "key_feed_multi_poi_detail_card_show_times", iLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multi hit freq control: show times >= ");
            sb.append(iLIZIZ);
            CrashlyticsWrapper.log("NearbyLifeFrequency", StringBuilderCache.release(sb));
            LJIILL = 304;
            return true;
        }
        if (!C1003610c7A.LJ(keva, "key_feed_multi_poi_detail_card_dislike_times", iLIZ, iLJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("multi hit freq control: dislike times >= ");
            sb2.append(iLIZ);
            sb2.append(" recordDays=");
            sb2.append(iLJ);
            CrashlyticsWrapper.log("NearbyLifeFrequency", StringBuilderCache.release(sb2));
            LJIILL = 303;
            return true;
        }
        if (!C1003610c7A.LJ(keva, "key_feed_multi_poi_detail_card_skip_times", iLIZJ, iLJ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("multi hit freq control: skip times >= ");
            sb3.append(iLIZJ);
            sb3.append(" recordDays=");
            sb3.append(iLJ);
            CrashlyticsWrapper.log("NearbyLifeFrequency", StringBuilderCache.release(sb3));
            LJIILL = 302;
            return true;
        }
        LJIILL = null;
        return false;
    }

    public static boolean LJIIIZ() {
        int iLIZIZ = NearbyFeedPoiDetailCardSetting.LIZ().LIZIZ();
        int iLIZ = NearbyFeedPoiDetailCardSetting.LIZ().LIZ();
        int iLIZJ = NearbyFeedPoiDetailCardSetting.LIZ().LIZJ();
        int iLJ = NearbyFeedPoiDetailCardSetting.LIZ().LJ();
        Keva keva = LIZ;
        if (!C1003610c7A.LIZLLL(keva, "key_feed_poi_detail_card_show_times", iLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit freq control: show times >= ");
            sb.append(iLIZIZ);
            CrashlyticsWrapper.log(5, "NearbyLifeFrequency", StringBuilderCache.release(sb));
            LJIILJJIL = 304;
            return true;
        }
        if (!C1003610c7A.LJ(keva, "key_feed_poi_detail_card_dislike_times", iLIZ, iLJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hit freq control: dislike times >= ");
            sb2.append(iLIZ);
            sb2.append(" recordDays=");
            sb2.append(iLJ);
            CrashlyticsWrapper.log(5, "NearbyLifeFrequency", StringBuilderCache.release(sb2));
            LJIILJJIL = 303;
            return true;
        }
        if (!C1003610c7A.LJ(keva, "key_feed_poi_detail_card_skip_times", iLIZJ, iLJ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("hit freq control: skip times >= ");
            sb3.append(iLIZJ);
            sb3.append(" recordDays=");
            sb3.append(iLJ);
            CrashlyticsWrapper.log(5, "NearbyLifeFrequency", StringBuilderCache.release(sb3));
            LJIILJJIL = 302;
            return true;
        }
        LJIILJJIL = null;
        return false;
    }

    static {
        NearbyFeedLifeRankBeans nearbyFeedLifeRankBeans;
        boolean z;
        List<NearbyFeedLifeRankBean> beans;
        Keva repo = Keva.getRepo("nearby_life_card_frequency");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = new ArrayList<>();
        LIZJ = new ArrayList<>();
        LIZLLL = new HashSet<>();
        MaxSizeLinkedHashMap<String, Long> maxSizeLinkedHashMap = new MaxSizeLinkedHashMap<>(CameraPositionSearchWaitTime.DEFAULT, 10);
        LJI = maxSizeLinkedHashMap;
        LJII = new ArrayList<>();
        LJIIIIZZ = new ArrayList<>();
        LJIILIIL = new LinkedHashMap();
        LJIILLIIL = new ArrayList<>();
        LJIIZILJ = new ArrayList<>();
        synchronized (maxSizeLinkedHashMap) {
            try {
                Object objFromJson = C09E0.LIZ().fromJson(repo.getString("key_feed_card_not_click_list", ""), NearbyFeedLifeRankBeans.class);
                Intrinsics.checkNotNull(objFromJson);
                nearbyFeedLifeRankBeans = (NearbyFeedLifeRankBeans) objFromJson;
                z = false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.fre3.nea167", "inmynot1clcar3", "java/lang/Throwable", ProfileManager.VERSION);
                nearbyFeedLifeRankBeans = new NearbyFeedLifeRankBeans(CollectionsKt__CollectionsKt.emptyList());
                z = true;
            }
            MaxSizeLinkedHashMap<String, Long> maxSizeLinkedHashMap2 = LJI;
            if (maxSizeLinkedHashMap2 != null && (beans = nearbyFeedLifeRankBeans.getBeans()) != null) {
                for (NearbyFeedLifeRankBean nearbyFeedLifeRankBean : beans) {
                    if (C1042450d7o.LIZLLL(NearbyFeedLifeListSetting.LIZ().LJFF(), nearbyFeedLifeRankBean.getDate())) {
                        maxSizeLinkedHashMap2.put(nearbyFeedLifeRankBean.getRankCode(), Long.valueOf(nearbyFeedLifeRankBean.getDate()));
                    } else {
                        z = true;
                    }
                }
            }
        }
        if (z) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c7h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList = new ArrayList();
                    MaxSizeLinkedHashMap<String, Long> maxSizeLinkedHashMap3 = C1003920c7f.LJI;
                    synchronized (maxSizeLinkedHashMap3) {
                        if (maxSizeLinkedHashMap3.isEmpty()) {
                            C1003920c7f.LIZ.storeString("key_feed_card_not_click_list", "");
                        }
                        for (Map.Entry<String, Long> entry : maxSizeLinkedHashMap3.entrySet()) {
                            Long value = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            long jLongValue = value.longValue();
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            arrayList.add(new NearbyFeedLifeRankBean(jLongValue, key));
                        }
                    }
                    C1003920c7f.LIZ.storeString("key_feed_card_not_click_list", GsonProtectorUtils.toJson(C09E0.LIZ(), new NearbyFeedLifeRankBeans(arrayList)));
                }
            });
        }
        if (!LIZ()) {
            LJ = true;
            LJFF = new Date().getTime();
        }
        if (LJIIIZ()) {
            LJIIJ = true;
            LJIIIZ = new Date().getTime();
        }
        if (LJIIIIZZ()) {
            LJIJI = true;
            LJIJ = new Date().getTime();
        }
        new ArrayList();
        new CopyOnWriteArrayList();
        new ArrayList();
        new ArrayList();
    }

    public static void LIZIZ(String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        HashSet<String> hashSet = LIZLLL;
        if (CollectionsKt___CollectionsKt.contains(hashSet, poiId)) {
            return;
        }
        hashSet.add(poiId);
        Keva keva = LIZ;
        synchronized (keva) {
            C1003610c7A.LIZJ(keva, "key_feed_shop_in_feed_show_times", poiId);
            keva.storeLong("key_offline_card_latest_show_time", new Date().getTime());
        }
    }

    public static void LJ(String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        ArrayList<String> arrayList = LIZJ;
        if (arrayList.contains(poiId)) {
            return;
        }
        arrayList.add(poiId);
        Keva keva = LIZ;
        synchronized (keva) {
            C1003610c7A.LIZJ(keva, "key_poi_mall_card_in_feed_show_times", poiId);
            keva.storeLong("key_offline_card_latest_show_time", new Date().getTime());
        }
    }

    public static void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ArrayList<String> arrayList = LJIILLIIL;
        if (!arrayList.contains(id) && id.length() != 0) {
            arrayList.add(id);
            Object obj = ((LinkedHashMap) LJIILIIL).get(id);
            if (obj == null) {
                obj = -1;
            }
            if (((Number) obj).intValue() < 0) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                LJIJJ = num.intValue();
            }
            Keva keva = LIZ;
            synchronized (keva) {
                C1003610c7A.LIZ(keva, "key_feed_multi_poi_detail_card_show_times");
            }
            CopyOnWriteArrayList<String> copyOnWriteArrayList = C1004040c7r.LIZ;
            C1004040c7r.LIZIZ.remove(id);
            C1004040c7r.LJII++;
        }
    }

    public static boolean LJFF(String element) throws NumberFormatException {
        boolean z;
        long j;
        if (element == null || element.length() == 0 || LIZIZ.contains(element)) {
            return false;
        }
        if (!LIZ()) {
            LJFF = new Date().getTime();
            LJ = true;
            return false;
        }
        Keva keva = LIZ;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(element, "element");
        String[] stringArray = keva.getStringArray("key_feed_card_click_list", new String[0]);
        Intrinsics.checkNotNull(stringArray);
        if (stringArray.length == 0) {
            z = true;
        } else {
            z = false;
        }
        long jLongValue = 0;
        if (!z) {
            if (stringArray.length < 2) {
                keva.storeStringArray("key_feed_card_click_list", new String[0]);
            } else {
                try {
                    String str = stringArray[0];
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    j = Long.parseLong(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.nea5", "chelinnat1dayli", "java/lang/Exception", ProfileManager.VERSION);
                    j = 0;
                }
                if (DateUtils.isSameDay(j)) {
                    if (!(!ArraysKt___ArraysKt.contains(stringArray, element))) {
                        return false;
                    }
                } else {
                    keva.storeStringArray("key_feed_card_click_list", new String[0]);
                }
            }
        }
        MaxSizeLinkedHashMap<String, Long> maxSizeLinkedHashMap = LJI;
        if (maxSizeLinkedHashMap.containsKey(element)) {
            Long l = maxSizeLinkedHashMap.get(element);
            if (l != null) {
                jLongValue = l.longValue();
            }
            if (!(!C1042450d7o.LIZLLL(NearbyFeedLifeListSetting.LIZ().LJFF(), jLongValue))) {
                return false;
            }
        }
        LIZIZ.add(0, element);
        return true;
    }

    public static void LIZJ(long j, String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (j < NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LIZLLL() && !z) {
            if (!LJIIZILJ.contains(id) && id.length() != 0) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LJ(), 30);
                Keva keva = LIZ;
                synchronized (keva) {
                    C1003610c7A.LIZIZ(keva, "key_feed_multi_poi_detail_card_skip_times", iCoerceAtLeast, true);
                }
            } else {
                return;
            }
        } else {
            Keva keva2 = LIZ;
            synchronized (keva2) {
                keva2.storeStringArray("key_feed_multi_poi_detail_card_skip_times", new String[0]);
            }
        }
        ArrayList<String> arrayList = LJIIZILJ;
        if (!arrayList.contains(id)) {
            arrayList.add(id);
        }
    }
}
