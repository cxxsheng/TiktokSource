package X;

import X.C1256010igG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0igG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256010igG {
    public static boolean LIZJ;
    public static final Integer[] LIZ = {7, 1, 3, 5, 9};
    public static final Integer[] LIZIZ = {8, 2, 4, 6};
    public static volatile boolean LIZLLL = true;

    public static void LIZ(long j) {
        List<String> listEmptyList;
        if (j <= 0) {
            return;
        }
        String string = TeenTimeManager.LJIIJ().getString("time_scene_record", null);
        if (string == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = new StringBuilder();
        if (listEmptyList.size() > 6) {
            listEmptyList = CollectionsKt___CollectionsKt.takeLast(listEmptyList, 6);
        }
        for (String str : listEmptyList) {
            if (str.length() > 0 && Long.parseLong(str) / 100 > j) {
                sb.append(str);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        TeenTimeManager.LJIIJ().storeString("time_scene_record", sb.toString());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TeenRecordHelper clean scene after reset, left scene: ");
        sb2.append((Object) sb);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(final int i) {
        int i2;
        String strValueOf;
        if (LIZLLL) {
            MapModeKtxKt.runOnUiThread(C1238740iEP.LIZJ, 500L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.protection.TeenRecordHelper$checkFirstLaunch$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1256010igG.LIZIZ(i);
                    return Unit.INSTANCE;
                }
            });
            LIZLLL = false;
            return;
        }
        long jLIZJ = TeenTimeManager.LIZJ();
        StringBuilder sb = new StringBuilder();
        Object obj = null;
        String string = TeenTimeManager.LJIIJ().getString("time_scene_record", null);
        if (string != null && string.length() != 0) {
            sb.append(string);
        }
        if (i == 1 && LIZJ && string != null && string.length() != 0) {
            i2 = 100;
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (((String) objPrevious).length() > 0) {
                    obj = objPrevious;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                long j = Long.parseLong(str);
                long j2 = 100;
                int i3 = (int) (j % j2);
                if (i3 == 1 || i3 == 3) {
                    if (TeenTimeManager.LIZJ() - (j / j2) < TeenTimeManager.LIZLLL()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("TeenRecordHelper already skip record scene: ");
                        sb2.append(i);
                        ALog.i("TeenTimeLock", StringBuilderCache.release(sb2));
                        return;
                    }
                }
            }
        } else {
            i2 = 100;
        }
        if (!LIZJ && string != null) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listSplit$default2) {
                if (((String) obj2).length() > 0) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                long j3 = Long.parseLong((String) arrayList.get(size - 1));
                long j4 = i2;
                if (ArraysKt___ArraysKt.contains(LIZ, Integer.valueOf((int) (j3 % j4)))) {
                    List listLIZJ = LIZJ(arrayList, true);
                    if (!((ArrayList) listLIZJ).isEmpty()) {
                        String strValueOf2 = String.valueOf((((Number) ((Pair) CollectionsKt___CollectionsKt.last(listLIZJ)).getSecond()).longValue() * j4) + 2);
                        sb.append(strValueOf2);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("TeenRecordHelper complete end scene: ");
                        sb3.append(strValueOf2);
                        ALog.i("TeenTimeLock", StringBuilderCache.release(sb3));
                    }
                }
            }
        }
        LIZJ = true;
        if (i == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            long j5 = i2;
            sb4.append(((jLIZJ - 1) * j5) + 8);
            sb4.append(',');
            sb4.append((jLIZJ * j5) + 7);
            strValueOf = StringBuilderCache.release(sb4);
        } else {
            strValueOf = String.valueOf((jLIZJ * i2) + i);
        }
        sb.append(strValueOf);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        TeenTimeManager.LJIIJ().storeString("time_scene_record", sb.toString());
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("TeenRecordHelper record new scene: ");
        sb5.append(strValueOf);
        sb5.append(", all scene: ");
        sb5.append((Object) sb);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb5));
    }

    public static List LIZJ(List list, boolean z) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        long jLIZLLL = TeenTimeManager.LIZLLL();
        int size = list.size();
        long j = 0;
        long j2 = 0;
        int i = 0;
        int i2 = -1;
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (str.length() > 0) {
                long j3 = Long.parseLong(str);
                long j4 = 100;
                int i4 = (int) (j3 % j4);
                long j5 = j3 / j4;
                boolean zContains = ArraysKt___ArraysKt.contains(LIZIZ, Integer.valueOf(i4));
                Integer[] numArr = LIZ;
                if (zContains && ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(i2)) && j5 > j2) {
                    long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j5 - j2, jLIZLLL + 1000);
                    arrayList.add(new Pair(Long.valueOf(j2), Long.valueOf(j2 + jCoerceAtMost)));
                    j += jCoerceAtMost;
                }
                if (i == size - 1 && ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(i4)) && z) {
                    long jLJI = TeenTimeManager.LJI() - j;
                    if (jLJI > 2000) {
                        if (jLJI > jLIZLLL) {
                            jLJI = jLIZLLL;
                        }
                        arrayList.add(new Pair(Long.valueOf(j5), Long.valueOf(j5 + jLJI)));
                        j += jLJI;
                    }
                }
                j2 = j5;
                i2 = i4;
            }
            i = i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenRecordHelper record: ");
        sb.append(list);
        sb.append(" trans to times: ");
        sb.append(arrayList);
        sb.append(", total time: ");
        sb.append(j);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        return arrayList;
    }
}
