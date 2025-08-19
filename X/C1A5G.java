package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A5G, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5G implements InterfaceC2177741A4r {
    public static volatile C1A5G LJIIL;
    public final boolean LIZ;
    public boolean LIZIZ;
    public long LJ;
    public final Keva LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Context LJIIJ;
    public boolean LIZJ = true;
    public volatile int LIZLLL = -1;
    public long LJFF = 10800;
    public TTNetThreadConfig.ThreadStackInitReason LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.TNC_DISABLED;

    public static C1A5G LIZIZ(Context context) {
        if (LJIIL == null) {
            synchronized (C1A5G.class) {
                if (LJIIL == null) {
                    LJIIL = new C1A5G(context);
                }
            }
        }
        return LJIIL;
    }

    public final String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJII);
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C1A5G(Context context) {
        KevaBuilder.getInstance().setContext(context);
        this.LIZ = ProcessUtils.LIZJ(context);
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("tt_stack_config", 1);
        this.LJIIJ = context;
    }

    public final void LIZJ(boolean z, boolean z2, int i) {
        try {
            if (this.LIZ) {
                this.LJI.storeBoolean("enable_stack_opt", z);
                this.LJI.storeBoolean("enable_stack_opt_fallback_fix", z2);
                this.LJI.storeLong("stack_opt_fallback_fix_interval_s", Long.valueOf(i).longValue());
            }
            if (this.LJIIIIZZ && this.LJIIIZ) {
                this.LJI.storeInt(LIZ("stack_opt_failures"), 0);
                this.LJI.storeLong(LIZ("stack_opt_failure_timestamp"), 0L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.con1.MultiProcStackOptConfig", "onTncRequestSucceeded", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
