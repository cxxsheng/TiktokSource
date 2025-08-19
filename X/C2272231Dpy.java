package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1Dpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272231Dpy {
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile String LJFF;
    public static long LJI;
    public static ConcurrentLinkedDeque<C2272201Dpv> LJII = new ConcurrentLinkedDeque<>();
    public static ConcurrentLinkedDeque<C2272211Dpw> LJIIIIZZ = new ConcurrentLinkedDeque<>();
    public static final ConcurrentLinkedDeque<C2272211Dpw> LJIIIZ = new ConcurrentLinkedDeque<>();
    public static final ConcurrentHashMap<String, C2272201Dpv> LJIIJ = new ConcurrentHashMap<>();
    public static final String LJIIJJI = "launch_so_schedule_repo";
    public static final String LJIIL = "launch_so_schedule_info_key";
    public static final String LJIILIIL = "launch_so_schedule_windows_key";
    public static final String LJIILJJIL = "launch_so_schedule_version_key";
    public static final int LJIILL = 1;
    public static final int LJIILLIIL = 2;
    public static volatile C2272231Dpy LJIIZILJ;
    public long LIZJ;
    public final ScheduledExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
    public final Keva LIZ = Keva.getRepo(LJIIJJI);

    public static C2272231Dpy LIZ() {
        if (LJIIZILJ == null) {
            synchronized (C2272231Dpy.class) {
                if (LJIIZILJ == null) {
                    LJIIZILJ = new C2272231Dpy();
                }
            }
        }
        return LJIIZILJ;
    }
}
