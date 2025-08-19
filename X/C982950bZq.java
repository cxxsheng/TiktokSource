package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.basic.utils.FreqConsumptionRecord;
import com.ss.android.ugc.aweme.basic.utils.NearbyFrequencyBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0bZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982950bZq {
    public static final Keva LIZ;
    public static List<FreqConsumptionRecord> LIZIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("nearby_frequency_record", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ() {
        List<FreqConsumptionRecord> listEmptyList;
        if (LIZIZ.isEmpty()) {
            try {
                Object objFromJson = new Gson().fromJson(LIZ.getString("frequency_consumption_record", "[]"), new TypeToken<List<? extends FreqConsumptionRecord>>() { // from class: X.0bZx
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                listEmptyList = (List) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nea63", "gfrecon83rec13", "java/lang/Throwable", ProfileManager.VERSION);
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZIZ = listEmptyList;
        }
        return LIZIZ;
    }

    public static NearbyFrequencyBean LIZJ(String str) {
        String string = LIZ.getString(O.C("frequency_cache-", str), "");
        CrashlyticsWrapper.log("NearbyTabPinTopFrequency", O.C("getFrequencyRule:", string));
        try {
            if (C1009520cGh.LIZ(string)) {
                return (NearbyFrequencyBean) new Gson().fromJson(string, NearbyFrequencyBean.class);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nea63", "gfrerul", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZ(String freqKey) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(freqKey, "freqKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeFrequency:");
        sb.append(freqKey);
        CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb));
        NearbyFrequencyBean nearbyFrequencyBeanLIZJ = LIZJ(freqKey);
        if (nearbyFrequencyBeanLIZJ == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<FreqConsumptionRecord> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ());
        if (nearbyFrequencyBeanLIZJ.needAddFreq()) {
            mutableList.add(new FreqConsumptionRecord(freqKey, jCurrentTimeMillis));
            long jLJIIJ = C1003980c7l.LJIIJ(nearbyFrequencyBeanLIZJ.getFreqTimeY(), jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableList) {
                FreqConsumptionRecord freqConsumptionRecord = (FreqConsumptionRecord) obj;
                String freqKey2 = null;
                if (freqConsumptionRecord != null) {
                    freqKey2 = freqConsumptionRecord.getFreqKey();
                }
                if (Intrinsics.areEqual(freqKey2, nearbyFrequencyBeanLIZJ.getFreqKey())) {
                    LongRange longRange = new LongRange(jLJIIJ, jCurrentTimeMillis);
                    if (freqConsumptionRecord == null || (lValueOf = Long.valueOf(freqConsumptionRecord.getDate())) == null || !longRange.contains(lValueOf.longValue())) {
                    }
                }
                arrayList.add(obj);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        LIZIZ = mutableList;
        Keva keva = LIZ;
        String json = GsonProtectorUtils.toJson(new Gson(), mutableList);
        json.toString();
        keva.storeString("frequency_consumption_record", json);
    }
}
