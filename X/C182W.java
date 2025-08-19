package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.182W, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182W {
    public Date LIZ;
    public ArrayList<C182Z> LIZIZ;
    public String LIZJ;
    public final List<Integer> LIZLLL;

    public C182W() {
        this(0);
    }

    public final boolean LJFF() {
        boolean z;
        boolean zIsEmpty = this.LIZIZ.isEmpty();
        Date date = this.LIZ;
        if (date != null && date.before(new Date())) {
            z = true;
        } else {
            z = false;
        }
        if (zIsEmpty && z) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZ != null || (!this.LIZIZ.isEmpty())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        Date date = this.LIZ;
        if (date != null) {
            iHashCode = date.hashCode();
        } else {
            iHashCode = 0;
        }
        return (((iHashCode * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String LIZ() {
        String str;
        if (this.LIZ == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(6);
        calendar.setTime(this.LIZ);
        int i2 = calendar.get(6) - i;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "";
                } else {
                    str = "后天";
                }
            } else {
                str = "明天";
            }
        } else {
            str = "今天";
        }
        if (str.length() == 0) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(simpleDateFormat.format(this.LIZ));
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        boolean z = true;
        if (this.LIZIZ.isEmpty()) {
            try {
                String strLIZ = LIZ();
                if (strLIZ.length() <= 0) {
                    z = false;
                }
                if (z) {
                    return strLIZ;
                }
                String str = new SimpleDateFormat("MM月dd日 HH:mm").format(this.LIZ);
                Intrinsics.checkNotNull(str);
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann15", "glocdes1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "请选择";
            }
        }
        try {
            if (this.LIZ == null) {
                return LJ(this, false, false, 7);
            }
            String str2 = new SimpleDateFormat("HH:mm").format(this.LIZ);
            String strLJ = LJ(this, false, false, 7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJ);
            sb.append(' ');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ann4.ann15", "glocdes1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            if (this.LIZJ.length() <= 0) {
                z = false;
            }
            if (z) {
                return this.LIZJ;
            }
            return "";
        }
    }

    public /* synthetic */ C182W(int i) {
        this(null, new ArrayList(), "", null);
    }

    public final String LIZJ(boolean z) {
        if (this.LIZIZ.isEmpty()) {
            return "不重复";
        }
        try {
            return LJ(this, z, true, 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann15", "grep7wee1str2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "不重复";
        }
    }

    public final String LIZLLL(boolean z) {
        boolean z2;
        SimpleDateFormat simpleDateFormat;
        if (z) {
            try {
                String strLIZ = LIZ();
                if (strLIZ.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return strLIZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann15", "gstlivtistr2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "请选择";
            }
        }
        if (z) {
            simpleDateFormat = new SimpleDateFormat("MM月dd日 HH:mm");
        } else {
            simpleDateFormat = new SimpleDateFormat("HH:mm");
        }
        String str = simpleDateFormat.format(this.LIZ);
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C182W)) {
            return false;
        }
        C182W c182w = (C182W) obj;
        if (this.LIZIZ.size() != c182w.LIZIZ.size()) {
            return false;
        }
        ArrayList<C182Z> arrayList = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<C182Z> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(AnnouncementTimeHelper.LIZ.getIndexMap().get(it.next().LIZ));
        }
        String string = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: X.02Cd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) t2, (Integer) t3);
            }
        }).toString();
        ArrayList<C182Z> arrayList3 = c182w.LIZIZ;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator<C182Z> it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(AnnouncementTimeHelper.LIZ.getIndexMap().get(it2.next().LIZ));
        }
        if (!Intrinsics.areEqual(string, CollectionsKt___CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: X.02Ce
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) t2, (Integer) t3);
            }
        }).toString())) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        Date date = this.LIZ;
        if (date == null) {
            date = new Date();
        }
        Date date2 = c182w.LIZ;
        if (date2 == null) {
            date2 = new Date();
        }
        calendar.setTime(date);
        int i = calendar.get(1);
        calendar.setTime(date2);
        if (i != calendar.get(1)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        AnnouncementTimeHelper announcementTimeHelper = AnnouncementTimeHelper.LIZ;
        sb.append(announcementTimeHelper.getDay(date));
        sb.append('-');
        sb.append(announcementTimeHelper.getHour(date));
        sb.append('-');
        sb.append(announcementTimeHelper.getMinute(date));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(announcementTimeHelper.getDay(date2));
        sb2.append('-');
        sb2.append(announcementTimeHelper.getHour(date2));
        sb2.append('-');
        sb2.append(announcementTimeHelper.getMinute(date2));
        if (!Intrinsics.areEqual(strRelease, StringBuilderCache.release(sb2))) {
            return false;
        }
        return true;
    }

    public C182W(Date date, ArrayList<C182Z> selectWeekdays, String defaultTimeStr, List<Integer> list) {
        Intrinsics.checkNotNullParameter(selectWeekdays, "selectWeekdays");
        Intrinsics.checkNotNullParameter(defaultTimeStr, "defaultTimeStr");
        this.LIZ = date;
        this.LIZIZ = selectWeekdays;
        this.LIZJ = defaultTimeStr;
        this.LIZLLL = list;
    }

    public static String LJ(C182W c182w, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4;
        int i2 = 0;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        c182w.getClass();
        HashMap map = new HashMap();
        map.put(0, "日");
        map.put(1, "一");
        map.put(2, "二");
        map.put(3, "三");
        map.put(4, "四");
        map.put(5, "五");
        map.put(6, "六");
        List<Integer> scheduledWeekdays = AnnouncementTimeHelper.LIZ.getScheduledWeekdays(c182w, z2);
        Iterator<Integer> it = scheduledWeekdays.iterator();
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (i3 == -1) {
                    i3 = iIntValue;
                }
                if (i4 != -1 && iIntValue - i4 > 1) {
                    z4 = false;
                    break;
                }
                i4 = iIntValue;
            } else {
                z4 = true;
                break;
            }
        }
        if (i3 != 0 || i4 != 6 || !z4) {
            if (z2 && scheduledWeekdays.size() == 7) {
                return "每天";
            }
            if (z4 && i4 - i3 > 2 && z3) {
                String str = String.format("每周%s至周%s", Arrays.copyOf(new Object[]{map.get(Integer.valueOf(i3)), map.get(Integer.valueOf(i4))}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringBuilder sb = new StringBuilder("每周");
            for (Object obj : scheduledWeekdays) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append((String) map.get(Integer.valueOf(((Number) obj).intValue())));
                if (z && i2 < scheduledWeekdays.size() - 1) {
                    sb.append("、");
                }
                i2 = i5;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "每天";
    }
}
