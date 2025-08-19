package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.RetryMode;

/* renamed from: X.1GcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340181GcH {
    public static final C2340181GcH LIZ = new C2340181GcH();
    public static long LIZIZ;
    public static int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;

    public final boolean LIZJ() {
        if (LIZIZ() == RetryMode.FUSE) {
            return true;
        }
        return false;
    }

    public final synchronized void LIZ() {
        int i = LIZJ + 1;
        LIZJ = i;
        if (LIZIZ == 0 && i >= LIZLLL) {
            LIZIZ = System.currentTimeMillis();
        }
    }

    static {
        int iLJIIZILJ;
        int iLJIILLIIL;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null) {
            iLJIIZILJ = c2343671Ghu.LJIIZILJ();
        } else {
            iLJIIZILJ = 10;
        }
        LIZLLL = iLJIIZILJ;
        C2343671Ghu c2343671Ghu2 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu2 != null) {
            iLJIILLIIL = c2343671Ghu2.LJIILLIIL();
        } else {
            iLJIILLIIL = 20;
        }
        LJ = iLJIILLIIL;
    }

    public final RetryMode LIZIZ() {
        if (LIZJ < LIZLLL) {
            return RetryMode.NORMAL;
        }
        if (System.currentTimeMillis() - LIZIZ < LJ * 60000) {
            return RetryMode.FUSE;
        }
        synchronized (this) {
            LIZJ = 0;
            LIZIZ = 0L;
        }
        return RetryMode.NORMAL;
    }
}
