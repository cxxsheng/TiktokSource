package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19iZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21657219iZ {
    public static List<InterfaceC21657619id> LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static C21657819if LJ;

    public static void LIZ(Thread thread) {
        if (LIZLLL && LJ != null) {
            ThreadPoolService threadPoolService = ThreadPoolService.INSTANCE;
            Intrinsics.checkNotNull(thread);
            threadPoolService.exempt(thread);
        }
    }
}
