package com.bytedance.android.livesdk.announce;

import X.C182W;
import X.C182Z;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class AnnouncementTimeHelper {
    public static final AnnouncementTimeHelper LIZ = new AnnouncementTimeHelper();
    public static final String[] LIZIZ = {"", "周日", "周一", "周二", "周三", "周四", "周五", "周六"};
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy|M月d日 E|HH|mm");
    public static final String LIZLLL = "每周一";
    public static final String LJ = "每周二";
    public static final String LJFF = "每周三";
    public static final String LJI = "每周四";
    public static final String LJII = "每周五";
    public static final String LJIIIIZZ = "每周六";
    public static final String LJIIIZ = "每周日";
    public static final LinkedHashMap<String, Integer> LJIIJ;
    public static final LinkedHashMap<Integer, String> LJIIJJI;
    public static final String[] LJIIL;

    public final String[] getARRAY_DATE_ITEM() {
        return LJIIL;
    }

    public final String getFRIDAY() {
        return LJII;
    }

    public final LinkedHashMap<String, Integer> getIndexMap() {
        return LJIIJ;
    }

    public final String getMONDAY() {
        return LIZLLL;
    }

    public final LinkedHashMap<Integer, String> getNameMap() {
        return LJIIJJI;
    }

    public final String getSATURDAY() {
        return LJIIIIZZ;
    }

    public final String getSUNDAY() {
        return LJIIIZ;
    }

    public final String getTHURSDAY() {
        return LJI;
    }

    public final String getTUESDAY() {
        return LJ;
    }

    public final String getWEDNESDAY() {
        return LJFF;
    }

    static {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("每周一", 1);
        linkedHashMap.put("每周二", 2);
        linkedHashMap.put("每周三", 3);
        linkedHashMap.put("每周四", 4);
        linkedHashMap.put("每周五", 5);
        linkedHashMap.put("每周六", 6);
        linkedHashMap.put("每周日", 0);
        LJIIJ = linkedHashMap;
        LinkedHashMap<Integer, String> linkedHashMap2 = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, Integer> entry2 = entry;
            linkedHashMap2.put(entry2.getValue(), entry2.getKey());
        }
        LJIIJJI = linkedHashMap2;
        Set<String> setKeySet = LJIIJ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        LJIIL = (String[]) setKeySet.toArray(new String[0]);
        new DateFormatSymbols().setShortWeekdays(LIZIZ);
    }

    public final String formatBanTime(long j) {
        try {
            String str = new SimpleDateFormat("MM月dd日 HH:mm").format(new Date(j));
            if (str == null) {
                return "";
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann31", "forban1ti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final String getDay(Date date) {
        if (date == null) {
            return "";
        }
        String str = LIZJ.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 4) {
            return "";
        }
        return (String) listSplit$default.get(1);
    }

    public final String getHour(Date date) {
        if (date == null) {
            return "";
        }
        String str = LIZJ.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 3) {
            return "";
        }
        return (String) listSplit$default.get(2);
    }

    public final String getMinute(Date date) {
        if (date == null) {
            return "";
        }
        String str = LIZJ.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 3) {
            return "";
        }
        return (String) listSplit$default.get(3);
    }

    public final int getScheduledDate(C182W c182w) {
        int iIntValue = 0;
        if (c182w == null) {
            return 0;
        }
        try {
            String str = new SimpleDateFormat("yyyyMMdd").format(c182w.LIZ);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull == null) {
                return 0;
            }
            iIntValue = intOrNull.intValue();
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann31", "gsch4da", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iIntValue;
        }
    }

    public final int getScheduledTime(C182W c182w) {
        if (c182w == null) {
            return 0;
        }
        String hour = getHour(c182w.LIZ);
        String minute = getMinute(c182w.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hour);
        sb.append(minute);
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringBuilderCache.release(sb));
        if (intOrNull == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final long getScheduleStartTime(C182W c182w) {
        long scheduleStartTime;
        Date date = null;
        if (c182w != null) {
            date = c182w.LIZ;
        }
        if (date == null) {
            return 0L;
        }
        boolean z = false;
        List<Integer> scheduledWeekdays = getScheduledWeekdays(c182w, false);
        if (scheduledWeekdays.isEmpty()) {
            return 0L;
        }
        Calendar calendar = Calendar.getInstance();
        Iterator<Integer> it = scheduledWeekdays.iterator();
        do {
            boolean z2 = true;
            if (it.hasNext()) {
                int iIntValue = it.next().intValue();
                Date date2 = c182w.LIZ;
                Intrinsics.checkNotNull(date2);
                if (calendar.getFirstDayOfWeek() != 1) {
                    z2 = false;
                }
                scheduleStartTime = getScheduleStartTime(0, date2, iIntValue, z2);
            } else {
                Date date3 = c182w.LIZ;
                Intrinsics.checkNotNull(date3);
                int iIntValue2 = ((Number) CollectionsKt___CollectionsKt.first((List) scheduledWeekdays)).intValue();
                if (calendar.getFirstDayOfWeek() == 1) {
                    z = true;
                }
                return getScheduleStartTime(1, date3, iIntValue2, z);
            }
        } while (scheduleStartTime <= calendar.getTimeInMillis());
        return scheduleStartTime;
    }

    public final List<Integer> getScheduledWeekdays(C182W c182w, boolean z) {
        if (c182w == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C182Z> it = c182w.LIZIZ.iterator();
        while (true) {
            int iIntValue = -1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = LJIIJ.get(it.next().LIZ);
            if (num != null) {
                iIntValue = num.intValue();
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).intValue() != -1) {
                arrayList2.add(next);
            }
        }
        List<Integer> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sorted(arrayList2));
        if (z && mutableList.size() > 1 && mutableList.get(0).intValue() == 0) {
            List<Integer> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList.subList(1, mutableList.size()));
            mutableList2.add(0);
            return mutableList2;
        }
        return mutableList;
    }

    public final long getScheduleStartTime(int i, Date date, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.add(4, i);
        if (z) {
            calendar.set(7, i2 + 1);
        } else {
            if (i2 == 0) {
                i2 = 7;
            }
            calendar.set(7, i2);
        }
        calendar.set(11, Integer.parseInt(getHour(date)));
        calendar.set(12, Integer.parseInt(getMinute(date)));
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
