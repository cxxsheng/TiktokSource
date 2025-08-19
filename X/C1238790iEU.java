package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import com.ss.android.ugc.aweme.launch.ColdCacheLaunchHelper;
import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.aweme.service.IPerfService;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238790iEU {
    public static volatile long LIZJ;
    public static volatile String LIZLLL;
    public static volatile boolean LIZ = true;
    public static final Object LIZIZ = new Object();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    @JvmStatic
    public static final void LIZJ() {
        if (!LIZ()) {
            return;
        }
        DelayWorkManager.GroupWork groupWorkLJFF = ColdCacheLaunchHelper.LIZIZ().LJFF("feed_preload");
        if (groupWorkLJFF != null) {
            ColdCacheLaunchHelper.LIZIZ().LJ(groupWorkLJFF);
        }
        LIZLLL();
    }

    @JvmStatic
    public static final void LIZLLL() {
        if (!LIZ()) {
            return;
        }
        Object obj = LIZIZ;
        synchronized (obj) {
            obj.notify();
            LIZ = false;
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (!LIZ || !ColdCacheLaunchOptAB.LIZLLL(1)) {
            return false;
        }
        Lazy lazy = ColdCacheLaunchHelper.LIZ;
        if (!((C1238850iEa) ColdCacheLaunchOptAB.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        IPerfService.Companion.getClass();
        if (!IPerfService.Companion.LIZ().hasAvailableLaunchCache()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        DelayWorkManager.GroupWork groupWorkLJFF;
        long jCurrentTimeMillis;
        if (LIZ() && (ColdCacheLaunchOptAB.LIZJ().LIZLLL() & 196608) > 0 && !TextUtils.isEmpty(str) && LJ.compareAndSet(false, true) && (groupWorkLJFF = ColdCacheLaunchHelper.LIZIZ().LJFF("feed_preload")) != null && !groupWorkLJFF.e) {
            Intrinsics.checkNotNull(str);
            long jLIZIZ = ColdCacheLaunchOptAB.LIZIZ(str);
            if (0 == jLIZIZ) {
                return;
            }
            long jLIZ = ColdCacheLaunchOptAB.LIZ(1);
            long j = jLIZIZ - jLIZ;
            if (Math.abs(j) > 500 && !groupWorkLJFF.e) {
                if (jLIZIZ > jLIZ) {
                    jCurrentTimeMillis = j - (System.currentTimeMillis() - LIZJ);
                } else {
                    jCurrentTimeMillis = jLIZIZ - (System.currentTimeMillis() - LIZJ);
                }
                if (501 <= jCurrentTimeMillis && jCurrentTimeMillis < jLIZIZ) {
                    DelayWorkManager.GroupWork groupWorkLIZLLL = groupWorkLJFF.LIZLLL();
                    synchronized (groupWorkLJFF.c) {
                        Iterator<Runnable> it = groupWorkLJFF.c.iterator();
                        while (it.hasNext()) {
                            groupWorkLIZLLL.LIZ(it.next());
                        }
                    }
                    ColdCacheLaunchHelper.LIZIZ().LIZ(groupWorkLJFF);
                    ColdCacheLaunchHelper.LIZIZ().LIZJ(jCurrentTimeMillis, groupWorkLIZLLL);
                    LIZLLL = str;
                    return;
                }
                if (jLIZIZ < jLIZ && jCurrentTimeMillis < 500) {
                    LIZJ();
                }
            }
        }
    }
}
