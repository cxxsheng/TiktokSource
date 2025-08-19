package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;
import com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207491BLc {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_rec_entry_did_available_action", 1);
    public static final Map<String, AbstractC2207651BLs> LIZIZ;

    public static C1BM1 LIZIZ() {
        if (C2EntryEasyQuitExp.LIZ()) {
            return C2EntryEasyQuitExp.LIZIZ().LIZJ();
        }
        if (C2EntryRoundQuitExp.LIZ()) {
            return C2207511BLe.LIZJ.LIZJ();
        }
        return null;
    }

    static {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2207651BLs[]{C2207681BLv.LIZIZ, C2207671BLu.LIZIZ, C2207661BLt.LIZIZ, C2207641BLr.LIZIZ});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((AbstractC2207651BLs) obj).LIZIZ(), obj);
        }
        LIZIZ = linkedHashMap;
    }

    public static boolean LIZJ() {
        Map<String, AbstractC2207651BLs> map = LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((AbstractC2207651BLs) entry.getValue()).LIZJ()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry2.getKey());
            sb.append(" hasMeet");
            C1BM2.LIZ(StringBuilderCache.release(sb));
        }
        return !linkedHashMap.isEmpty();
    }

    public static final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("couldUpdate return false: ");
        sb.append(str);
        C1BM2.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String key, Object obj) {
        AbstractC2207541BLh abstractC2207541BLh;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (C2EntryEasyQuitExp.LIZ() || C2EntryRoundQuitExp.LIZ()) {
            if (!C14OR.LIZIZ.LIZIZ()) {
                LIZ("not VISIBLE");
                return;
            }
            if (!C1516505pw.LIZ()) {
                LIZ("setting hide");
                return;
            }
            WeakStatus weakStatus = WeakStatus.NORMAL;
            Keva keva = C2207481BLb.LIZ;
            if (weakStatus != C2207481BLb.LIZIZ()) {
                LIZ("current status is Weak");
                return;
            }
            C1BM1 c1bm1LIZIZ = LIZIZ();
            if (c1bm1LIZIZ == null) {
                LIZ("config is null");
                return;
            }
            if (C2EntryEasyQuitExp.LIZ()) {
                abstractC2207541BLh = C1BL6.LIZJ;
            } else {
                abstractC2207541BLh = C2207511BLe.LIZJ;
            }
            long jLIZ = abstractC2207541BLh.LIZ();
            if (jLIZ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLIZ2 = c1bm1LIZIZ.LIZ();
                C2207721BLz c2207721BLzLIZIZ = c1bm1LIZIZ.LIZIZ();
                if (c2207721BLzLIZIZ != null) {
                    jLIZIZ = c2207721BLzLIZIZ.LIZIZ();
                } else {
                    jLIZIZ = 1;
                }
                if (jLIZIZ > jLIZ2) {
                    LIZ("y > x");
                    return;
                }
                long j = 86400000;
                long j2 = ((jLIZ2 - jLIZIZ) * j) + jLIZ;
                long j3 = jLIZ + (jLIZ2 * j);
                if (jCurrentTimeMillis < j2) {
                    LIZ("curTime < startTime");
                    return;
                }
                if (jCurrentTimeMillis > j3) {
                    LIZ("curTime > endTime");
                    return;
                }
                AbstractC2207651BLs abstractC2207651BLs = (AbstractC2207651BLs) ((LinkedHashMap) LIZIZ).get(key);
                if (abstractC2207651BLs == null) {
                    return;
                }
                abstractC2207651BLs.LIZLLL(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update:");
                sb.append(abstractC2207651BLs.LIZIZ());
                sb.append(" [value: ");
                sb.append(abstractC2207651BLs.LJ());
                sb.append(" - isMeet: ");
                sb.append(abstractC2207651BLs.LIZJ());
                sb.append(']');
                C1BM2.LIZ(StringBuilderCache.release(sb));
                return;
            }
            LIZ("getEnterSt < 0");
        }
    }
}
