package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.structure.LimitQueue;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061020dbl {
    public static final HashMap<String, C1061080dbr> LIZ = new HashMap<>();

    public static void LIZ(C1061080dbr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZ;
        if (str != null) {
            LIZ.put(str, config);
        }
    }

    public static void LIZJ(String str) {
        C1061080dbr c1061080dbr;
        if (str.length() != 0 && (c1061080dbr = LIZ.get(str)) != null) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1);
            Iterator<C1061160dbz> it = c1061080dbr.LIZJ.iterator();
            while (it.hasNext()) {
                C1061160dbz next = it.next();
                if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(LJ(String.valueOf(next.LIZIZ), c1061080dbr));
                }
            }
        }
    }

    public static void LIZLLL(String str) {
        C1061080dbr c1061080dbr = LIZ.get(str);
        if (c1061080dbr != null) {
            Keva repo = Keva.getRepo(str);
            Integer num = c1061080dbr.LIZLLL;
            if (num != null) {
                num.intValue();
                if (repo != null) {
                    repo.erase(LJ("max_count", c1061080dbr));
                }
            }
        }
    }

    public static boolean LJII(String repoName) {
        int i;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        C1061080dbr c1061080dbr = LIZ.get(repoName);
        if (c1061080dbr != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva repo = Keva.getRepo(repoName);
            Iterator<C1061160dbz> it = c1061080dbr.LIZJ.iterator();
            while (it.hasNext()) {
                C1061160dbz next = it.next();
                String[] strArrLJI = LJI(String.valueOf(next.LIZIZ), c1061080dbr);
                if (strArrLJI.length != 0 && strArrLJI.length >= next.LIZ) {
                    for (String str : strArrLJI) {
                        if (LJFF(next, jCurrentTimeMillis) - Long.parseLong(str) <= next.LIZIZ * 86400000) {
                        }
                    }
                    return false;
                }
            }
            Integer num = c1061080dbr.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                if (repo != null) {
                    i = repo.getInt(LJ("max_count", c1061080dbr), 0);
                } else {
                    i = 0;
                }
                if (i >= iIntValue) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void LIZIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        C1061080dbr c1061080dbr = LIZ.get(repoName);
        if (c1061080dbr != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva repo = Keva.getRepo(repoName);
            Iterator<C1061160dbz> it = c1061080dbr.LIZJ.iterator();
            while (it.hasNext()) {
                C1061160dbz next = it.next();
                String[] strArrLJI = LJI(String.valueOf(next.LIZIZ), c1061080dbr);
                LimitQueue limitQueue = new LimitQueue(next.LIZ - 1);
                for (String str : strArrLJI) {
                    if (Math.abs(LJFF(next, jCurrentTimeMillis) - Long.parseLong(str)) < next.LIZ * 86400000) {
                        limitQueue.enqueue(str);
                    }
                }
                limitQueue.enqueue(String.valueOf(jCurrentTimeMillis));
                Keva repo2 = Keva.getRepo(c1061080dbr.LIZ);
                if (repo2 != null) {
                    String strLJ = LJ(String.valueOf(next.LIZIZ), c1061080dbr);
                    LinkedList list = limitQueue.toList();
                    Intrinsics.checkNotNullExpressionValue(list, "toList(...)");
                    repo2.storeStringArray(strLJ, (String[]) list.toArray(new String[0]));
                }
            }
            Integer num = c1061080dbr.LIZLLL;
            if (num != null) {
                num.intValue();
                if (repo != null) {
                    String strLJ2 = LJ("max_count", c1061080dbr);
                    repo.storeInt(strLJ2, repo.getInt(strLJ2, 0) + 1);
                }
            }
        }
    }

    public static String[] LJI(String str, C1061080dbr c1061080dbr) {
        String[] stringArray;
        Keva repo = Keva.getRepo(c1061080dbr.LIZ);
        if (repo == null || (stringArray = repo.getStringArray(LJ(str, c1061080dbr), new String[0])) == null) {
            return new String[0];
        }
        return stringArray;
    }

    public static String LJ(String str, C1061080dbr c1061080dbr) {
        String curUserId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1061080dbr.LIZ);
        sb.append("_frequency_limitation_");
        sb.append(str);
        if (c1061080dbr.LIZIZ) {
            curUserId = AccountProxyService.userService().getCurUserId();
        } else {
            curUserId = "";
        }
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static long LJFF(C1061160dbz c1061160dbz, long j) {
        if (c1061160dbz.LIZJ) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        }
        return j;
    }

    public static boolean LJIIIIZZ(int i, String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        C1061080dbr c1061080dbr = LIZ.get(repoName);
        if (c1061080dbr == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<C1061160dbz> it = c1061080dbr.LIZJ.iterator();
        if (!it.hasNext()) {
            return true;
        }
        C1061160dbz next = it.next();
        String[] strArrLJI = LJI(String.valueOf(next.LIZIZ), c1061080dbr);
        if (strArrLJI.length == 0 || LJFF(next, jCurrentTimeMillis) - Long.parseLong((String) ArraysKt___ArraysKt.last(strArrLJI)) > i * 86400000) {
            return true;
        }
        return false;
    }
}
