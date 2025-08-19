package X;

import com.ss.android.ugc.aweme.experiment.XiaoyiDonationConfig;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.TimeRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.13Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20030513Iu {
    public final long LIZ = System.currentTimeMillis() + 300000;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final List<Long> LJ;

    public C20030513Iu() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, XiaoyiDonationConfig.LIZ().getDonationShowStartHour());
        calendar.set(12, XiaoyiDonationConfig.LIZ().getDonationShowStartMin());
        int i = 0;
        calendar.set(14, 0);
        this.LIZIZ = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        this.LIZJ = calendar2.getTimeInMillis();
        this.LJ = new ArrayList();
        Calendar calendar3 = Calendar.getInstance();
        calendar3.add(5, 1);
        calendar3.set(11, XiaoyiDonationConfig.LIZ().getDonationShowStartHour());
        calendar3.set(12, XiaoyiDonationConfig.LIZ().getDonationShowStartMin());
        calendar3.set(14, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        do {
            ((ArrayList) this.LJ).add(Long.valueOf(timeInMillis));
            timeInMillis += 86400000;
            i++;
        } while (i < 6);
        this.LIZLLL = this.LIZJ - this.LIZIZ;
    }

    public static void LIZ(long j, long j2, List list, Function1 function1) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C20030613Iv c20030613Iv = (C20030613Iv) list.get(i);
            int iIntValue = ((Number) function1.invoke(((C20030613Iv) list.get(i)).LIZIZ)).intValue();
            int i2 = 0;
            while (true) {
                if (i2 >= iIntValue) {
                    break;
                }
                long jMin = Math.min(7200000 + j, j2);
                c20030613Iv.LIZLLL.add(new C0IU3(j, jMin));
                if (jMin == j2) {
                    j = j2;
                    break;
                } else {
                    i2++;
                    j = jMin;
                }
            }
            if (j == j2) {
                return;
            }
        }
    }

    public static void LIZIZ(long j, long j2, List list, Function1 function1) {
        int i;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        Map<Integer, Float> map = DonationCenterImpl.g;
        Map<Integer, Float> map2 = DonationCenterImpl.f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i2 = calendar.get(11);
        while (true) {
            i = 7200000;
            if (i2 >= 24) {
                break;
            }
            Float f = map.get(Integer.valueOf(i2));
            float fFloatValue4 = 0.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int i3 = i2 - 1;
            Float f2 = map.get(Integer.valueOf(i3));
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            float f3 = 2;
            float f4 = (fFloatValue + fFloatValue2) / f3;
            Float f5 = map2.get(Integer.valueOf(i2));
            if (f5 != null) {
                fFloatValue3 = f5.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            Float f6 = map2.get(Integer.valueOf(i3));
            if (f6 != null) {
                fFloatValue4 = f6.floatValue();
            }
            float f7 = (fFloatValue3 + fFloatValue4) / f3;
            int iIntValue = ((Number) TimeRandom.LJ.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        linkedHashMap.put(Long.valueOf(j), Float.valueOf((f4 + f7) / f3));
                    }
                } else {
                    linkedHashMap.put(Long.valueOf(j), Float.valueOf(f7));
                }
            } else {
                linkedHashMap.put(Long.valueOf(j), Float.valueOf(f4));
            }
            j += 7200000;
            i2 += 2;
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.entrySet(), new Comparator() { // from class: X.02C8
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Float) ((Map.Entry) t3).getValue(), (Float) ((Map.Entry) t2).getValue());
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) ((Map.Entry) it.next()).getKey()).longValue()));
        }
        int size = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int iIntValue2 = ((Number) function1.invoke(((C20030613Iv) list.get(i5)).LIZIZ)).intValue();
            int i6 = 0;
            while (i6 < iIntValue2) {
                if (i4 < arrayList.size()) {
                    long jLongValue = ((Number) arrayList.get(i4)).longValue();
                    ((C20030613Iv) list.get(i5)).LIZLLL.add(new C0IU3(jLongValue, Math.min(i + jLongValue, j2)));
                    i4++;
                }
                i6++;
                i = 7200000;
            }
        }
    }
}
