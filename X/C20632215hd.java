package X;

import android.os.Looper;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IMonitorService;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20632215hd {
    public final String LIZ;
    public final HashMap<String, Long> LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public final HashSet<String> LIZLLL;
    public final HashSet<String> LJ;
    public final HashSet<String> LJFF;
    public final IMonitorService LJI;

    public static boolean LIZIZ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ() && !this.LIZLLL.contains(name)) {
            IMonitorService iMonitorService = this.LJI;
            if (iMonitorService != null) {
                iMonitorService.startFpsMonitor(name);
            }
            this.LIZLLL.add(name);
        }
    }

    public final void LJFF(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ() && this.LIZLLL.contains(name)) {
            IMonitorService iMonitorService = this.LJI;
            if (iMonitorService != null) {
                iMonitorService.stopFpsMonitor(name);
            }
            this.LIZLLL.remove(name);
        }
    }

    public final void LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ()) {
            if (this.LIZIZ.containsKey(name)) {
                this.LIZIZ.remove(name);
            }
            this.LIZJ.put(name, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ() && this.LIZJ.containsKey(name)) {
            HashMap<String, Long> map = this.LIZIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.LIZJ.get(name);
            Intrinsics.checkNotNull(l);
            map.put(name, Long.valueOf(jCurrentTimeMillis - l.longValue()));
            this.LIZJ.remove(name);
        }
    }

    public C20632215hd(String name) {
        IMonitorService monitorService;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashSet<>();
        this.LJ = new HashSet<>();
        this.LJFF = new HashSet<>();
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            monitorService = iEShoppingService.getMonitorService();
        } else {
            monitorService = null;
        }
        this.LJI = monitorService;
    }

    public final void LIZLLL(final Runnable runnable, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ()) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.15hf
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    if (this.a.LIZJ.containsKey(name)) {
                        this.a.LIZJ(name);
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                }
            });
        }
    }
}
