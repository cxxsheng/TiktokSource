package X;

import Y.ARunnableS155S0000000_27;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import java.util.concurrent.atomic.AtomicInteger;

@ABKey("MainThreadPoolOptAB")
/* renamed from: X.0iCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237460iCL {
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static boolean LIZIZ = false;
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static int LIZLLL = 5;
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static int LJFF = 3000;
    public static final AtomicInteger LJI = new AtomicInteger(0);

    @Group(isDefault = true, value = "默认")
    public static C1237470iCM LJII = new C1237470iCM();

    public static int LIZ() {
        AtomicInteger atomicInteger = LIZJ;
        if (atomicInteger.get() < 2) {
            LazyInitUtils.initValueSafe(atomicInteger, new ARunnableS155S0000000_27(16));
        }
        return LIZLLL;
    }

    public static void LIZIZ(Keva keva) {
        C1237470iCM c1237470iCM = (C1237470iCM) ABManager.getInstance().getValueSafely(true, "MainThreadPoolOptAB", 31744, C1237470iCM.class, LJII);
        LJII = c1237470iCM;
        keva.storeBoolean("main_thread_pool_opt_enable", c1237470iCM.LIZ);
        keva.storeInt("main_thread_pool_opt_pool_size", LJII.LIZIZ);
        keva.storeInt("main_thread_pool_opt_keep_alive_time", LJII.LIZJ);
        keva.storeInt("main_thread_pool_opt_version", LJII.LIZLLL);
    }
}
