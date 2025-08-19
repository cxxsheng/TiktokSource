package X;

import com.bytedance.locallife.live.goodsshelves.manager.RetryMode;

/* renamed from: X.1GcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340331GcW {
    public static final C2340331GcW LIZ = new C2340331GcW();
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
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF != null) {
            iLJIIZILJ = c2343681GhvLJFF.LJIIZILJ();
        } else {
            iLJIIZILJ = 10;
        }
        LIZLLL = iLJIIZILJ;
        C2343681Ghv c2343681GhvLJFF2 = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF2 != null) {
            iLJIILLIIL = c2343681GhvLJFF2.LJIILLIIL();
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
