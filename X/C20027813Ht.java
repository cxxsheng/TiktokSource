package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorHideMaxNumExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20027813Ht {
    public static int LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static boolean LJI;
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dy_select_brand_repo", 1);
    public static Set<String> LJ = new LinkedHashSet();
    public static final ConcurrentHashMap<String, Long> LJFF = new ConcurrentHashMap<>();

    public static void LIZ() {
        if (!LJI) {
            Keva keva = LIZ;
            LIZIZ = keva.getInt("dy_select_label_show_count", 0);
            LIZJ = keva.getInt("dy_select_anchor_show_count", 0);
            LIZLLL = keva.getLong("last_update_date", System.currentTimeMillis());
            Set<String> stringSet = keva.getStringSet("dy_select_processed_items", new LinkedHashSet());
            Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
            LJ = stringSet;
            LJI = true;
        }
        if (!DateUtils.LJI(LIZLLL, System.currentTimeMillis())) {
            LIZIZ = 0;
            LIZJ = 0;
            LJ = new LinkedHashSet();
            LIZLLL = System.currentTimeMillis();
            Keva keva2 = LIZ;
            keva2.storeInt("dy_select_label_show_count", 0);
            keva2.storeInt("dy_select_anchor_show_count", 0);
            keva2.storeLong("last_update_date", LIZLLL);
            keva2.storeStringSet("dy_select_processed_items", LJ);
        }
    }

    public static void LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "dy_select_label_show_count")) {
            int i = LIZIZ + 1;
            LIZIZ = i;
            LIZ.storeInt(str, i);
        } else {
            if (!Intrinsics.areEqual(str, "dy_select_anchor_show_count")) {
                return;
            }
            int i2 = LIZJ + 1;
            LIZJ = i2;
            LIZ.storeInt(str, i2);
        }
    }

    public static boolean LIZJ(String str, String str2) {
        if (str2 == null || !Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        LIZ();
        if (LJ.size() < DySelectAnchorAndLabelFrequencyControlExp.LIZIZ().LJ() || LJ.contains(str2)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Aweme aweme, String str, String str2) {
        String aid;
        String aid2;
        Object next;
        Object key;
        Long l = null;
        if (aweme != null) {
            String aid3 = aweme.getAid();
            if (aid3 != null && LJFF.containsKey(aid3)) {
                return;
            }
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                ConcurrentHashMap<String, Long> concurrentHashMap = LJFF;
                concurrentHashMap.put(aid2, Long.valueOf(System.currentTimeMillis()));
                if (concurrentHashMap.size() > ((Number) DySelectAnchorHideMaxNumExp.LIZ.getValue()).intValue()) {
                    Set<Map.Entry<String, Long>> setEntrySet = concurrentHashMap.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Iterator<T> it = setEntrySet.iterator();
                    if (!it.hasNext()) {
                        next = null;
                    } else {
                        next = it.next();
                        if (it.hasNext()) {
                            Object value = ((Map.Entry) next).getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            long jLongValue = ((Number) value).longValue();
                            do {
                                Object next2 = it.next();
                                Object value2 = ((Map.Entry) next2).getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                                long jLongValue2 = ((Number) value2).longValue();
                                if (jLongValue > jLongValue2) {
                                    next = next2;
                                    jLongValue = jLongValue2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    Map.Entry entry = (Map.Entry) next;
                    if (entry != null && (key = entry.getKey()) != null) {
                        LJFF.remove(key);
                    }
                }
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            l = aweme.authorUserId;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", l);
        eventMapBuilderNewBuilder.appendParam("brand_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyin_select_brand_hide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.DYSelectBrandFrequencyControlManager", "com.ss.android.ugc.aweme.util.DYSelectBrandFrequencyControlManager", "mobBrandShieldEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
