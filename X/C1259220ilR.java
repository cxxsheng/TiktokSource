package X;

import Y.AComparatorS64S0000000_10;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaConstants;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0ilR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259220ilR {
    public static long LIZ;
    public static volatile Keva LIZIZ;
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final HashMap<Integer, Boolean> LIZLLL = new HashMap<>();

    public static void LIZJ() {
        if (LIZIZ == null) {
            synchronized (C1259220ilR.class) {
                if (LIZIZ == null) {
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("applog_event_cache", 0);
                    LIZ = System.currentTimeMillis() / 1000;
                    LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
                }
            }
        }
    }

    public static ArrayList<String> LIZ(int i) {
        if (Boolean.TRUE.equals(LIZLLL.get(Integer.valueOf(i)))) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_");
        String strRelease = StringBuilderCache.release(sb);
        Set<String> setKeySet = LIZIZ.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet();
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : setKeySet) {
            if (str.startsWith(strRelease)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList, new AComparatorS64S0000000_10(27));
        return arrayList;
    }

    public static void LIZIZ(int i, String str) {
        int iIncrementAndGet = LIZJ.incrementAndGet();
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(LIZ);
        sb.append("_");
        if (iIncrementAndGet >= 0 && iIncrementAndGet <= 10000) {
            if (iIncrementAndGet < 10) {
                sb.append("0000");
            } else if (iIncrementAndGet < 100) {
                sb.append("000");
            } else if (iIncrementAndGet < 1000) {
                sb.append("00");
            } else if (iIncrementAndGet < 10000) {
                sb.append("0");
            }
            sb.append(iIncrementAndGet);
            LIZIZ.storeStringJustDisk(sb.toString(), str);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("index value error ,val is ");
        sb2.append(iIncrementAndGet);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
