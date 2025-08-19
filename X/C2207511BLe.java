package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1BLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207511BLe extends AbstractC2207541BLh {
    public static final C2207511BLe LIZJ = new C2207511BLe();

    public C2207511BLe() {
        super("c2_rec_entry_new_strategy_v3");
    }

    public final void LIZLLL() {
        Keva keva = this.LIZ;
        if (keva != null) {
            keva.clear();
        }
        Keva keva2 = C2207491BLc.LIZ;
        if (keva2 != null) {
            keva2.clear();
        }
    }

    public final C1BM1 LIZJ() {
        int i;
        List<String> listLIZLLL = C2EntryRoundQuitExp.LIZIZ().LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentRoundConfig : keyList: ");
        sb.append(listLIZLLL);
        sb.append(" index: ");
        Keva keva = this.LIZ;
        int i2 = 0;
        if (keva != null) {
            i = keva.getInt("c2_current_round_index", 0);
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append('}');
        C1BM2.LIZ(StringBuilderCache.release(sb));
        Keva keva2 = this.LIZ;
        if (keva2 != null) {
            i2 = keva2.getInt("c2_current_round_index", 0);
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, i2);
        if (orNull == null) {
            return null;
        }
        return C2EntryRoundQuitExp.LIZIZ().LIZJ().get(orNull);
    }
}
