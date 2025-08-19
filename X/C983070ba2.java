package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.BubbleWithFreqKeyBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;

/* renamed from: X.0ba2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983070ba2 {
    public static final Object LIZ = new Object();
    public static final Object LIZIZ = new Object();
    public static List<BubbleWithFreqKeyBean> LIZJ;
    public static Map<String, NearbyGeneralBubbleFrequencyBean> LIZLLL;
    public static final Keva LJ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("nearby_general_bubble_frequency", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static List LIZJ() {
        List list;
        List<BubbleWithFreqKeyBean> arrayList;
        List<BubbleWithFreqKeyBean> list2 = LIZJ;
        if (list2 != null) {
            return list2;
        }
        String string = LJ.getString("general_bubble_show_by_frequency_key", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                list = (List) new Gson().fromJson(string, new TypeToken<List<? extends BubbleWithFreqKeyBean>>() { // from class: X.0ba4
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea27", "ggenbubsrecinn", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log("NearbyGeneralBubbleTag", "read show history record error");
            }
        } else {
            list = null;
        }
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        LIZJ = arrayList;
        return list;
    }

    public static Map LIZLLL() {
        Map map;
        Map<String, NearbyGeneralBubbleFrequencyBean> linkedHashMap;
        Map<String, NearbyGeneralBubbleFrequencyBean> map2 = LIZLLL;
        if (map2 != null) {
            return map2;
        }
        String string = LJ.getString("general_frequency_key", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                map = (Map) new Gson().fromJson(string, new TypeToken<Map<String, ? extends NearbyGeneralBubbleFrequencyBean>>() { // from class: X.0ba3
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea27", "ggenfrerecinn", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log("NearbyGeneralBubbleTag", "read frequency history record error");
            }
        } else {
            map = null;
        }
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LIZLLL = linkedHashMap;
        return map;
    }

    public static void LIZIZ(NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean) {
        synchronized (LIZIZ) {
            Map mapLIZLLL = LIZLLL();
            if (mapLIZLLL == null) {
                mapLIZLLL = new LinkedHashMap();
            }
            Map<String, NearbyGeneralBubbleFrequencyBean> mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZLLL);
            mutableMap.put(nearbyGeneralBubbleFrequencyBean.getFreqKey(), nearbyGeneralBubbleFrequencyBean);
            LIZLLL = mutableMap;
            Keva keva = LJ;
            String json = new Gson().toJson(mutableMap);
            json.toString();
            keva.storeString("general_frequency_key", json);
        }
    }

    public static void LJFF(int i) {
        LJ.storeLong(String.valueOf(i), System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBubbleTypeLastShowTime: bubbleType = ");
        sb.append(i);
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    public static void LIZ(List list) {
        Long lValueOf;
        if (list != null && !list.isEmpty()) {
            synchronized (LIZ) {
                List listLIZJ = LIZJ();
                if (listLIZJ == null || listLIZJ.isEmpty()) {
                    listLIZJ = new ArrayList();
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean = (NearbyGeneralBubbleFrequencyBean) it.next();
                    String freqKey = nearbyGeneralBubbleFrequencyBean.getFreqKey();
                    if (freqKey != null && nearbyGeneralBubbleFrequencyBean.needAddFreq()) {
                        ((List) objectRef.element).add(new BubbleWithFreqKeyBean(freqKey, jCurrentTimeMillis));
                        long jLJIIJ = C1003980c7l.LJIIJ(nearbyGeneralBubbleFrequencyBean.getFreqTimeY(), jCurrentTimeMillis);
                        Iterable iterable = (Iterable) objectRef.element;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            BubbleWithFreqKeyBean bubbleWithFreqKeyBean = (BubbleWithFreqKeyBean) obj;
                            String freqKey2 = null;
                            if (bubbleWithFreqKeyBean != null) {
                                freqKey2 = bubbleWithFreqKeyBean.getFreqKey();
                            }
                            if (Intrinsics.areEqual(freqKey2, nearbyGeneralBubbleFrequencyBean.getFreqKey())) {
                                LongRange longRange = new LongRange(jLJIIJ, jCurrentTimeMillis);
                                if (bubbleWithFreqKeyBean == null || (lValueOf = Long.valueOf(bubbleWithFreqKeyBean.getDate())) == null || !longRange.contains(lValueOf.longValue())) {
                                }
                            }
                            arrayList.add(obj);
                        }
                        objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    }
                }
                LIZJ = (List) objectRef.element;
                Keva keva = LJ;
                String json = new Gson().toJson(objectRef.element);
                json.toString();
                keva.storeString("general_bubble_show_by_frequency_key", json);
            }
        }
    }

    public static boolean LJ(NearbyGeneralBubbleFrequencyBean frequencyBean) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(frequencyBean, "frequencyBean");
        boolean z = true;
        if (!frequencyBean.needReadFreq()) {
            return true;
        }
        synchronized (LIZ) {
            List listLIZJ = LIZJ();
            if (listLIZJ == null) {
                return true;
            }
            if (listLIZJ.isEmpty()) {
                return true;
            }
            if (frequencyBean.getFreqKey() == null) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLJIIJ = C1003980c7l.LJIIJ(frequencyBean.getFreqTimeY(), jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZJ) {
                BubbleWithFreqKeyBean bubbleWithFreqKeyBean = (BubbleWithFreqKeyBean) obj;
                String freqKey = null;
                if (bubbleWithFreqKeyBean != null) {
                    freqKey = bubbleWithFreqKeyBean.getFreqKey();
                }
                if (Intrinsics.areEqual(freqKey, frequencyBean.getFreqKey())) {
                    LongRange longRange = new LongRange(jLJIIJ, jCurrentTimeMillis);
                    if (bubbleWithFreqKeyBean != null && (lValueOf = Long.valueOf(bubbleWithFreqKeyBean.getDate())) != null && longRange.contains(lValueOf.longValue())) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList.size() >= frequencyBean.getFreqCountX()) {
                z = false;
            }
            return z;
        }
    }
}
