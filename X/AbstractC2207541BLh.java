package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2207541BLh {
    public final Keva LIZ;
    public final C2207701BLx LIZIZ;

    public final long LIZ() {
        Keva keva = this.LIZ;
        if (keva == null) {
            return -1L;
        }
        return keva.getLong("c2_enter_strategy_st", -1L);
    }

    public final void LIZIZ() {
        Keva keva = this.LIZIZ.LIZ;
        if (keva == null || !keva.getBoolean("c2_has_data_moved", false)) {
            C2207701BLx c2207701BLx = this.LIZIZ;
            Keva keva2 = C2207481BLb.LIZ;
            boolean zLIZLLL = C2207481BLb.LIZLLL();
            Keva keva3 = c2207701BLx.LIZ;
            if (keva3 != null) {
                keva3.storeBoolean("c2_entry_is_auto_weak", zLIZLLL);
            }
            Keva keva4 = this.LIZIZ.LIZ;
            if (keva4 != null) {
                keva4.storeBoolean("c2_has_data_moved", true);
            }
        }
    }

    public AbstractC2207541BLh(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
        this.LIZIZ = new C2207701BLx(repoName);
    }
}
