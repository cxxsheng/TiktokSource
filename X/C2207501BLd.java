package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryReturnStrongExp;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1BLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207501BLd {
    public static boolean LIZIZ;
    public static final C2207501BLd LIZ = new C2207501BLd();
    public static final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_recommend_entry_recover_weak", 1);

    public static int LIZ() {
        Keva keva = LIZJ;
        if (keva == null) {
            return 0;
        }
        return keva.getInt("c2_recover_cycle_index", 0);
    }

    public static void LIZJ() {
        Keva keva = LIZJ;
        if (keva != null) {
            keva.storeInt("c2_recover_cycle_index", 0);
            keva.storeBoolean("c2_last_force_weak", false);
        }
    }

    public static boolean LIZIZ() {
        long j;
        long jLongValue;
        List<Integer> listEmptyList;
        int iIntValue;
        if (!C2EntryReturnStrongExp.LIZ()) {
            return false;
        }
        Keva keva = C2207481BLb.LIZ;
        if (!C2207481BLb.LJIIIIZZ()) {
            return false;
        }
        int iLIZ = LIZ();
        if (C2EntryReturnStrongExp.LIZJ() == 0 || iLIZ >= C2EntryReturnStrongExp.LIZJ()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva2 = LIZJ;
        if (keva2 != null) {
            j = keva2.getLong("c2_weak_start_time", 0L);
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf.longValue() != 0) {
            jLongValue = lValueOf.longValue();
        } else {
            if (keva2 != null) {
                keva2.storeLong("c2_weak_start_time", jCurrentTimeMillis);
            }
            jLongValue = jCurrentTimeMillis;
        }
        long j2 = jCurrentTimeMillis - jLongValue;
        if (!C2EntryReturnStrongExp.LIZ() || C2EntryReturnStrongExp.LIZJ() <= 0 || (listEmptyList = C2EntryReturnStrongExp.LIZIZ().LJFF()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, iLIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        if (j2 < iIntValue * 86400000) {
            return false;
        }
        return true;
    }
}
