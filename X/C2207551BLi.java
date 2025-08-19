package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;

/* renamed from: X.1BLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207551BLi {
    public static final void LIZ() {
        if (C2EntryEasyQuitExp.LIZ()) {
            C1BL6 c1bl6 = C1BL6.LIZJ;
            c1bl6.LIZJ();
            Keva keva = c1bl6.LIZIZ.LIZ;
            if (keva != null) {
                keva.storeBoolean("c2_entry_is_auto_weak", false);
            }
        }
        if (C2EntryRoundQuitExp.LIZ()) {
            C2207511BLe c2207511BLe = C2207511BLe.LIZJ;
            c2207511BLe.LIZLLL();
            Keva keva2 = c2207511BLe.LIZIZ.LIZ;
            if (keva2 != null) {
                keva2.storeBoolean("c2_entry_is_auto_weak", false);
            }
        }
    }
}
