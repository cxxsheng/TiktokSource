package X;

import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

/* renamed from: X.1Fl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320111Fl0 {
    public static final String LJIIIZ;
    public static final ExecutorService LJIIJ;
    public static volatile C2320111Fl0 LJIIJJI;
    public Application LIZ;
    public volatile long LIZIZ;
    public final List<C2320221FlB> LIZJ = new CopyOnWriteArrayList();
    public final List<C2320221FlB> LIZLLL = new CopyOnWriteArrayList();
    public final Map<String, Long> LJ = new ConcurrentHashMap();
    public final List<C2320221FlB> LJFF = new CopyOnWriteArrayList();
    public final TransmitHandler LJI;
    public RunnableC2319551Fk6 LJII;
    public boolean LJIIIIZZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mira/morpheus");
        sb.append(C2320111Fl0.class.getSimpleName());
        LJIIIZ = StringBuilderCache.release(sb);
        LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static C2320111Fl0 LJ() {
        if (LJIIJJI == null) {
            synchronized (C2320111Fl0.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new C2320111Fl0();
                }
            }
        }
        return LJIIJJI;
    }

    public final synchronized List<C2320221FlB> LIZLLL() {
        if (this.LJIIIIZZ) {
            return new ArrayList(this.LIZLLL);
        }
        return null;
    }

    public C2320111Fl0() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ServerPluginConfigManager_<init>_mMainHandler");
        this.LJI = transmitHandler;
        this.LJII = null;
        this.LJIIIIZZ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1Fk6, java.lang.Runnable] */
    public final void LJIIIIZZ(final long j) {
        if (j < 300) {
            return;
        }
        RunnableC2319551Fk6 runnableC2319551Fk6 = this.LJII;
        if (runnableC2319551Fk6 != null) {
            QmiHandler.removeCallbacks2(this.LJI, runnableC2319551Fk6);
        }
        ?? r3 = new Runnable() { // from class: X.1Fk6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!C2319461Fjx.LIZ().LIZIZ) {
                    C2320111Fl0 c2320111Fl0 = this.b;
                    if (c2320111Fl0.LIZ != null) {
                        MiraLogger.LIZ(C2320111Fl0.LJIIIZ, "asyncFetchPlugins start");
                        C2320111Fl0.LJIIJ.execute(new RunnableC2320091Fky(c2320111Fl0));
                    }
                }
                this.b.LJI.postDelayed(this, j * 1000);
            }
        };
        this.LJII = r3;
        this.LJI.postDelayed(r3, j * 1000);
    }

    public static boolean LIZJ(String str) {
        if (!C2319901Fkf.LIZJ.LIZJ()) {
            return false;
        }
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (!pluginLIZJ.LJI() || pluginLIZJ.LJIILL()) {
            return false;
        }
        if (C435150Gv8.LIZ == null) {
            synchronized (C435150Gv8.class) {
                if (C435150Gv8.LIZ == null) {
                    C435150Gv8.LIZ = new C435150Gv8();
                }
            }
        }
        C435150Gv8.LIZ.getClass();
        C435150Gv8.LIZIZ.execute(new RunnableC459020HsX(pluginLIZJ, new C459040HsZ(pluginLIZJ.a, pluginLIZJ.f8075m)));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(X.C2320221FlB r10) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2320111Fl0.LJI(X.1FlB):boolean");
    }

    public final void LIZIZ(int i, String str) {
        C2320221FlB c2320221FlB;
        int i2;
        if (LIZJ(str)) {
            return;
        }
        synchronized (this) {
            Iterator it = ((CopyOnWriteArrayList) this.LJFF).iterator();
            while (true) {
                if (it.hasNext()) {
                    c2320221FlB = (C2320221FlB) it.next();
                    if (TextUtils.equals(c2320221FlB.LIZ, str)) {
                        break;
                    }
                } else {
                    c2320221FlB = null;
                    Iterator it2 = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C2320221FlB c2320221FlB2 = (C2320221FlB) it2.next();
                        if (TextUtils.equals(c2320221FlB2.LIZ, str)) {
                            c2320221FlB = c2320221FlB2;
                            break;
                        }
                    }
                }
            }
            if (!C2319901Fkf.LIZJ.LIZIZ()) {
                C2320001Fkp c2320001Fkp = (C2320001Fkp) ((HashMap) C2320021Fkr.LIZ().LIZJ).get(str);
                if (c2320001Fkp != null && ((i2 = c2320001Fkp.LIZJ) == 5 || i2 == 6)) {
                    C2320081Fkx.LIZIZ().LIZLLL(str);
                }
                C2320081Fkx.LIZIZ().LIZ(str);
                MiraLogger.LIZ("mira/morpheus", String.format("addFlag %s", str));
                if (C2320081Fkx.LIZIZ().LIZJ(str)) {
                    C2320081Fkx.LIZIZ().LIZLLL(str);
                    return;
                }
            }
            if (c2320221FlB != null) {
                c2320221FlB.LJIIIZ = false;
                LJII(c2320221FlB, i, C1251480iYx.LIZ(this.LIZ));
                return;
            }
            C2320001Fkp c2320001Fkp2 = new C2320001Fkp(str, 0, 6);
            c2320001Fkp2.LJI = -101;
            C2320021Fkr.LIZ().LIZLLL(c2320001Fkp2);
            if (!C2319901Fkf.LIZJ.LIZIZ()) {
                C2320081Fkx.LIZIZ().LIZLLL(str);
            }
            MiraLogger.LIZ("mira/morpheus", String.format("notifyStateChanged by downloadAndInstall => name = %s , status = %d", str, Integer.valueOf(c2320001Fkp2.LIZJ)));
        }
    }

    public final void LJFF(JSONArray jSONArray, JSONArray jSONArray2) {
        List<C2320221FlB> list;
        ArrayList arrayList = new ArrayList();
        LIZ(jSONArray, arrayList, false);
        LIZ(jSONArray2, arrayList, true);
        synchronized (this) {
            ((CopyOnWriteArrayList) this.LIZJ).clear();
            ((CopyOnWriteArrayList) this.LIZLLL).clear();
            ((CopyOnWriteArrayList) this.LJFF).clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2320221FlB c2320221FlB = (C2320221FlB) it.next();
                int i = c2320221FlB.LJIIL;
                if (i == 3) {
                    c2320221FlB.LJIILJJIL = true;
                    ((CopyOnWriteArrayList) this.LIZJ).add(c2320221FlB);
                } else if (i == 0) {
                    ((CopyOnWriteArrayList) this.LIZLLL).add(c2320221FlB);
                } else if (i == 1) {
                    ((CopyOnWriteArrayList) this.LJFF).add(c2320221FlB);
                }
            }
            this.LJIIIIZZ = true;
            Iterator it2 = ((CopyOnWriteArrayList) C2320301FlJ.LIZ().LIZ).iterator();
            while (it2.hasNext()) {
                try {
                    ((InterfaceC2320351FlO) it2.next()).LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.sta3.PluginStateManager", "onFetchSuccess", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C2320181Fl7.LIZJ().LJFF(this.LIZLLL);
            C2320181Fl7.LIZJ().LJFF(this.LJFF);
            list = this.LIZLLL;
        }
        boolean zLIZ = C1251480iYx.LIZ(this.LIZ);
        Iterator it3 = ((CopyOnWriteArrayList) list).iterator();
        while (it3.hasNext()) {
            C2320221FlB c2320221FlB2 = (C2320221FlB) it3.next();
            if (c2320221FlB2.LJIIL == 0 && !LIZJ(c2320221FlB2.LIZ)) {
                LJII(c2320221FlB2, 0, zLIZ);
            }
        }
    }

    public static boolean LJIIIZ(C2320221FlB c2320221FlB, List list, boolean z) {
        C2320221FlB c2320221FlB2;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                c2320221FlB2 = (C2320221FlB) it.next();
                if (TextUtils.equals(c2320221FlB2.LIZ, c2320221FlB.LIZ)) {
                    break;
                }
            } else {
                c2320221FlB2 = null;
                break;
            }
        }
        if (c2320221FlB2 != null) {
            copyOnWriteArrayList.remove(c2320221FlB2);
            copyOnWriteArrayList.add(c2320221FlB);
            C2320181Fl7 c2320181Fl7LIZJ = C2320181Fl7.LIZJ();
            synchronized (c2320181Fl7LIZJ) {
                if (!MiraMorpheusHelper.LIZ) {
                    return true;
                }
                if (C2320181Fl7.LIZLLL(c2320221FlB.LIZJ)) {
                    c2320181Fl7LIZJ.LIZ(14100, c2320221FlB);
                }
                return true;
            }
        }
        if (z) {
            copyOnWriteArrayList.add(c2320221FlB);
            C2320181Fl7.LIZJ().LJ(c2320221FlB);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(org.json.JSONArray r12, java.util.List r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2320111Fl0.LIZ(org.json.JSONArray, java.util.List, boolean):void");
    }

    public static void LJII(C2320221FlB c2320221FlB, int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDownloadPlugin: ");
        sb.append(c2320221FlB.toString());
        sb.append(" downloadTaskLevel: ");
        sb.append(i);
        sb.append(" autoInstall: ");
        sb.append(true);
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        try {
            Plugin pluginLJII = C457880Hqh.LJII(c2320221FlB.LIZ);
            if (pluginLJII != null && z && pluginLJII.r) {
                C2320141Fl3.LIZIZ().LIZLLL(c2320221FlB.LIZIZ, 3, c2320221FlB.LIZ);
                String str = c2320221FlB.LIZ;
                C2320001Fkp c2320001Fkp = new C2320001Fkp(str, 0, 6);
                c2320001Fkp.LJI = -103;
                C2320021Fkr.LIZ().LIZLLL(c2320001Fkp);
                if (!C2319901Fkf.LIZJ.LIZIZ()) {
                    C2320081Fkx.LIZIZ().LIZLLL(c2320221FlB.LIZ);
                }
                MiraLogger.LIZ("mira/morpheus", String.format("notifyStateChanged by startDownloadPlugin => name = %s , status = %d", str, Integer.valueOf(c2320001Fkp.LIZJ)));
                return;
            }
            if (LJI(c2320221FlB)) {
                if (!C2319901Fkf.LIZJ.LIZIZ()) {
                    C2320081Fkx.LIZIZ().LIZLLL(c2320221FlB.LIZ);
                }
            } else {
                if (pluginLJII != null) {
                    C458990HsU.LIZJ().LJIIJJI(c2320221FlB.LIZIZ, c2320221FlB.LJIIJ, c2320221FlB.LJIIJJI, pluginLJII.a);
                }
                C2320141Fl3.LIZIZ().LIZ(null, c2320221FlB, c2320221FlB.LJIILIIL, i, true, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.ServerPluginConfigManager", "com_bytedance_morpheus_mira_http_ServerPluginConfigManager__startDownloadPlugin$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = c2320221FlB.LIZ;
            C2320001Fkp c2320001Fkp2 = new C2320001Fkp(str2, 0, 6);
            c2320001Fkp2.LJI = -100;
            c2320001Fkp2.LJIIIIZZ = e;
            C2320021Fkr.LIZ().LIZLLL(c2320001Fkp2);
            if (!C2319901Fkf.LIZJ.LIZIZ()) {
                C2320081Fkx.LIZIZ().LIZLLL(c2320221FlB.LIZ);
            }
            MiraLogger.LIZ("mira/morpheus", String.format("notifyStateChanged by startDownloadPlugin:catch => name = %s , status = %d", str2, Integer.valueOf(c2320001Fkp2.LIZJ)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
