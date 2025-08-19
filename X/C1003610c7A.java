package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.PoiShowInfo;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.TimeBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0c7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003610c7A {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();

    public static List LJII(String str) {
        if (str != null && str.length() != 0) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), str);
            if (jsonElement instanceof JsonObject) {
                Object objFromJson = GsonProtectorUtils.fromJson(C09E0.LIZ(), str, (Class<Object>) PoiShowInfo.class);
                if (objFromJson == null) {
                    return new ArrayList();
                }
                return new ArrayList(CollectionsKt__CollectionsJVMKt.listOf(objFromJson));
            }
            if (jsonElement instanceof JsonArray) {
                Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(C09E0.LIZ(), str, PoiShowInfo[].class);
                if (objArr == null) {
                    return new ArrayList();
                }
                return new ArrayList(ArraysKt___ArraysKt.toList(objArr));
            }
            return new ArrayList();
        }
        return new ArrayList();
    }

    public static int LJFF(Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = keva.getString(key, "");
        if (string == null || string.length() == 0) {
            return 0;
        }
        try {
            TimeBean timeBean = (TimeBean) C09E0.LIZ().fromJson(string, TimeBean.class);
            if (!DateUtils.isSameDay(timeBean.getDate())) {
                return 0;
            }
            return timeBean.getTimes();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.nea5", "gcoubnat1day", "java/lang/Throwable", ProfileManager.VERSION);
            keva.storeString(key, "");
            return 0;
        }
    }

    public static void LIZ(Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = keva.getString(key, "");
        if (string != null && string.length() != 0) {
            try {
                TimeBean timeBean = (TimeBean) C09E0.LIZ().fromJson(string, TimeBean.class);
                if (DateUtils.isSameDay(timeBean.getDate())) {
                    keva.storeString(key, GsonProtectorUtils.toJson(C09E0.LIZ(), new TimeBean(timeBean.getDate(), timeBean.getTimes() + 1)));
                    return;
                } else {
                    keva.storeString(key, GsonProtectorUtils.toJson(C09E0.LIZ(), new TimeBean(new Date().getTime(), 1)));
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.nea5", "acansbnat1daytim1", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        keva.storeString(key, GsonProtectorUtils.toJson(C09E0.LIZ(), new TimeBean(new Date().getTime(), 1)));
    }

    public static boolean LIZLLL(Keva keva, String key, int i) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        if (i <= 0) {
            return false;
        }
        String string = keva.getString(key, "");
        if (string == null || string.length() == 0) {
            return true;
        }
        try {
            TimeBean timeBean = (TimeBean) C09E0.LIZ().fromJson(string, TimeBean.class);
            if (DateUtils.isSameDay(timeBean.getDate())) {
                if (timeBean.getTimes() >= i) {
                    return false;
                }
            } else {
                keva.storeString(key, "");
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.nea5", "chcansbnat1day", "java/lang/Throwable", ProfileManager.VERSION);
            keva.storeString(key, "");
            return true;
        }
    }

    public static void LIZJ(Keva keva, String key, String poiId) {
        List arrayList;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        String string = keva.getString(key, "");
        try {
            Intrinsics.checkNotNull(string);
            arrayList = LJII(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.nea5", "gpoinat1sli", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPoiNaturalShowList parse error : ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(4, "NearbyFrequencyHelper", StringBuilderCache.release(sb));
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (C1042450d7o.LIZLLL(1, ((PoiShowInfo) obj).getDate())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.add(new PoiShowInfo(poiId, new Date().getTime()));
        keva.storeString(key, GsonProtectorUtils.toJson(C09E0.LIZ(), arrayList3));
    }

    public static void LIZIZ(Keva keva, String key, int i, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String[] stringArray = keva.getStringArray(key, new String[0]);
        Intrinsics.checkNotNull(stringArray);
        String[] strArr = (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(new Date().getTime()));
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                Intrinsics.checkNotNull(str);
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if (C1042450d7o.LIZLLL(i, jLongValue)) {
                    arrayList.add(str);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        }
        keva.storeStringArray(key, strArr);
    }

    public static boolean LJ(Keva keva, String key, int i, int i2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String[] stringArray = keva.getStringArray(key, new String[0]);
        if (stringArray == null || stringArray.length == 0) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            if (C1042450d7o.LIZLLL(i2, jLongValue)) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() >= i) {
            return false;
        }
        return true;
    }

    public static int LJI(Keva keva, String key, int i, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String[] stringArray = keva.getStringArray(key, new String[0]);
        if (stringArray == null || stringArray.length == 0) {
            return 0;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (String str : stringArray) {
                Intrinsics.checkNotNull(str);
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if (C1042450d7o.LIZLLL(i, jLongValue)) {
                    arrayList.add(str);
                }
            }
            return arrayList.size();
        }
        return stringArray.length;
    }
}
