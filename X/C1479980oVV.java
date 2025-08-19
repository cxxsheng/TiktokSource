package X;

import android.content.Context;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0oVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479980oVV {
    public static C1479980oVV LIZLLL;
    public static final Map<String, Pair<Boolean, String>> LJ = new LinkedHashMap();
    public static final String[] LJFF = {"IESSaliency", "ttquic", "avframework", "ies_render", "agora", "zegoliveroom", "bytertc", "bytevc1enc", "byteaudio"};
    public static final String[] LJI = {"avframework", "bytertc", "byteaudio"};
    public final Context LIZ = C1621630sBy.LJI();
    public boolean LIZIZ;
    public InterfaceC1433380nIL LIZJ;

    public static C1479980oVV LIZJ() {
        if (LIZLLL == null) {
            synchronized (C1479980oVV.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1479980oVV();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZLLL() {
        try {
            Object[] objArr = new Object[0];
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C624702Pa.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.common.IESAppLogger", true, C1479980oVV.class.getClassLoader()), "sharedInstance", C624702Pa.LJI(objArr)), null, C624702Pa.LJII(objArr));
                ALogger.e("LiveBroadcastContext", "loadIESAppLogger success:");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "calsta3metwclaloa1", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.liv46", "loiesapplog1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveBroadcastContext", "loadIESAppLogger:", e2);
        }
    }

    public final InterfaceC1433380nIL LIZ() {
        if (this.LIZJ == null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            scopeManager.getClass();
            C0QCN c0qcn = (C0QCN) ScopeManager.LJFF(companion, C0QCN.class);
            if (c0qcn == null) {
                this.LIZJ = new C638680Oud();
                ALogger.e("LiveBroadcastContext", "init effectHostService error.");
            } else {
                this.LIZJ = c0qcn.LLILLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init effectHostService ");
                sb.append(this.LIZJ.hashCode());
                ALogger.i("LiveBroadcastContext", StringBuilderCache.release(sb));
            }
        }
        return this.LIZJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0148, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0149, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.l.bro.liv46", "in", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1479980oVV.LIZIZ():void");
    }
}
