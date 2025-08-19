package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Fl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320181Fl7 {
    public static C2320181Fl7 LIZJ;
    public final ConcurrentHashMap<String, Map<String, Long>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<String> LIZIZ = new ConcurrentLinkedQueue<>();

    public static C2320181Fl7 LIZJ() {
        if (LIZJ == null) {
            synchronized (C2320181Fl7.class) {
                if (LIZJ == null) {
                    LIZJ = new C2320181Fl7();
                }
            }
        }
        return LIZJ;
    }

    public final synchronized void LJ(C2320221FlB c2320221FlB) {
        if (!MiraMorpheusHelper.LIZ) {
            return;
        }
        if (LIZLLL(c2320221FlB.LIZJ)) {
            LIZ(14100, c2320221FlB);
        }
    }

    public static boolean LIZLLL(String str) {
        try {
            return new URL(str).getPath().startsWith("/v1/resource");
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.rep7.PCDNRecorder", "isPCDNUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final synchronized void LJFF(List<C2320221FlB> list) {
        if (!MiraMorpheusHelper.LIZ) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            C2320221FlB c2320221FlB = (C2320221FlB) it.next();
            if (LIZLLL(c2320221FlB.LIZJ)) {
                LIZ(14100, c2320221FlB);
            }
        }
    }

    public final synchronized void LIZ(int i, C2320221FlB c2320221FlB) {
        C2319741FkP.LIZ().getClass();
        C2319741FkP.LIZJ.LIZJ(i, c2320221FlB.LIZ, c2320221FlB.LIZIZ, -1L, -1, null, System.currentTimeMillis(), c2320221FlB.LJIILL, c2320221FlB.LIZJ, c2320221FlB.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doReporter: ");
        sb.append(i);
        sb.append(" ");
        sb.append(c2320221FlB.LIZ);
        MiraLogger.LIZIZ("PCDN", StringBuilderCache.release(sb), null);
    }

    public final synchronized void LIZIZ(int i, C2320221FlB c2320221FlB, long j) {
        C2319741FkP.LIZ().getClass();
        C2319741FkP.LIZJ.LIZ(i, c2320221FlB.LIZ, c2320221FlB.LIZIZ, j, System.currentTimeMillis(), c2320221FlB.LJIILL, c2320221FlB.LIZJ, c2320221FlB.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doReporter: ");
        sb.append(i);
        sb.append(" ");
        sb.append(c2320221FlB.LIZ);
        sb.append(" ");
        sb.append(j);
        MiraLogger.LIZIZ("PCDN", StringBuilderCache.release(sb), null);
    }

    public final synchronized void LJI(DownloadInfo downloadInfo, C2320221FlB c2320221FlB, int i, RuntimeException runtimeException) {
        if (!MiraMorpheusHelper.LIZ) {
            C2319741FkP.LIZ().getClass();
            C2319741FkP.LIZJ.LIZJ(i, c2320221FlB.LIZ, c2320221FlB.LIZIZ, -1L, 0, runtimeException, System.currentTimeMillis(), c2320221FlB.LJIILL, c2320221FlB.LIZJ, c2320221FlB.LIZLLL);
        } else {
            if (LIZLLL(downloadInfo.getConnectionUrl())) {
                LIZ(14105, c2320221FlB);
            } else {
                C2319741FkP.LIZ().getClass();
                C2319741FkP.LIZJ.LIZJ(i, c2320221FlB.LIZ, c2320221FlB.LIZIZ, -1L, 0, runtimeException, System.currentTimeMillis(), c2320221FlB.LJIILL, c2320221FlB.LIZJ, c2320221FlB.LIZLLL);
            }
        }
    }
}
