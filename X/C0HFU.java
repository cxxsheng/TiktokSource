package X;

import android.app.Application;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutManager;
import com.bytedance.bdp.appbase.service.shortcut.chain.ProcessChainInstall;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFU {
    public final LinkedHashMap<String, ArrayList<ShortcutResultCallback>> LIZ = new LinkedHashMap<>();
    public final Queue<ShortcutRequest> LIZIZ = new LinkedList();
    public int LIZJ = 0;
    public final /* synthetic */ ShortcutManager LIZLLL;

    public final int LIZIZ() {
        int i;
        synchronized (this) {
            i = this.LIZJ;
        }
        return i;
    }

    public final boolean LIZJ() {
        if (LIZIZ() != 3 && ThreadMethodProxy.isAlive((Thread) this.LIZLLL.LJI.getValue())) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        Object objPoll;
        if (!LIZJ()) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.LIZLLL.LIZIZ, "ShortcutInstallQueue has been release");
                return;
            }
            return;
        }
        synchronized (this) {
            objPoll = ((LinkedList) this.LIZIZ).poll();
            if (objPoll != null) {
                LIZLLL(1);
            } else {
                LIZLLL(0);
            }
        }
        final ShortcutRequest shortcutRequest = (ShortcutRequest) objPoll;
        if (shortcutRequest != null) {
            final ShortcutManager shortcutManager = this.LIZLLL;
            BdpAppContext bdpAppContext = shortcutManager.LIZ;
            Looper looper = ((HandlerThread) shortcutManager.LJI.getValue()).getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "mHandlerThread.looper");
            final ProcessChainInstall processChainInstall = new ProcessChainInstall(bdpAppContext, shortcutRequest, looper);
            processChainInstall.LJFF = new C0HFX() { // from class: X.0wxL
                /* JADX WARN: Removed duplicated region for block: B:31:0x0220  */
                /* JADX WARN: Type inference failed for: r5v0, types: [X.0wxV, java.lang.Object] */
                @Override // X.C0HFX
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ() {
                    /*
                        Method dump skipped, instructions count: 1020
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1804760wxL.LIZIZ():void");
                }

                @Override // X.C0HFX
                public final void LIZJ(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                    this.LIZ.LIZ(shortcutRequest, ResultType.INSTALL_SUCCESS);
                }

                @Override // X.C0HFX
                public final void LIZ(ResultType resultType) {
                    Intrinsics.checkNotNullParameter(resultType, "resultType");
                    this.LIZ.LIZ(shortcutRequest, resultType);
                    shortcutManager.LJIIIIZZ = shortcutRequest.getShortcutEntity();
                }
            };
            if (processChainInstall.LJIIJ == null) {
                processChainInstall.LJIIJ = new C0HFR();
            }
            C0HFR c0hfr = processChainInstall.LJIIJ;
            if (c0hfr != null) {
                c0hfr.a = processChainInstall.LIZ.getCurrentActivity();
            }
            C0HFR c0hfr2 = processChainInstall.LJIIJ;
            if (c0hfr2 != null) {
                Application application = processChainInstall.LIZ.getApplicationContext();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.app.Application");
                C0HFY c0hfy = new C0HFY() { // from class: X.0HFM
                    @Override // X.C0HFY
                    public final void onHide() {
                        processChainInstall.LJIIIZ = false;
                        QmiHandler.removeMessages2(processChainInstall.LJ, 1001);
                        final ProcessChainInstall processChainInstall2 = processChainInstall;
                        processChainInstall2.LJ.postDelayed(new Runnable() { // from class: X.0HFL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i;
                                ProcessChainInstall processChainInstall3 = processChainInstall2;
                                synchronized (processChainInstall3) {
                                    i = processChainInstall3.LJIIJJI;
                                }
                                if (i == 1) {
                                    processChainInstall2.LIZIZ(ResultType.USER_CANCEL, null);
                                }
                            }
                        }, 500L);
                    }

                    @Override // X.C0HFY
                    public final void onShow() {
                        processChainInstall.LJIIIZ = true;
                        ProcessChainInstall processChainInstall2 = processChainInstall;
                        QmiHandler.removeMessages2(processChainInstall2.LJ, 1001);
                        processChainInstall2.LIZLLL(1001, 20000L);
                    }
                };
                Intrinsics.checkNotNullParameter(application, "application");
                c0hfr2.b = c0hfy;
                application.registerActivityLifecycleCallbacks(c0hfr2);
                c0hfr2.c = SystemClock.elapsedRealtime();
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
                BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(bdpHandler, "SystemShortcutDialogWatcher_startWatch");
                c0hfr2.f = bdpHandler;
            }
            processChainInstall.LIZLLL(1000, 0L);
            processChainInstall.LIZLLL(1001, ProcessChainInstall.LJIILIIL.getValue().longValue());
        }
    }

    public final void LIZLLL(int i) {
        synchronized (this) {
            this.LIZJ = i;
        }
    }

    public C0HFU(ShortcutManager shortcutManager) {
        this.LIZLLL = shortcutManager;
    }

    public final void LIZ(ShortcutRequest shortcutRequest, ResultType resultType) {
        ArrayList<ShortcutResultCallback> arrayListRemove;
        String strLIZJ = C0HCX.LIZJ(shortcutRequest.getShortcutEntity());
        synchronized (this) {
            arrayListRemove = this.LIZ.remove(strLIZJ);
        }
        ArrayList<ShortcutResultCallback> arrayList = arrayListRemove;
        if (arrayList != null) {
            ShortcutManager shortcutManager = this.LIZLLL;
            Iterator<ShortcutResultCallback> it = arrayList.iterator();
            while (it.hasNext()) {
                ShortcutResultCallback next = it.next();
                if (C0HFO.LIZ[resultType.ordinal()] == 1) {
                    next.onSuccess(null);
                } else {
                    shortcutManager.getClass();
                    next.onFail(ShortcutManager.LIZ(resultType));
                }
            }
            arrayList.clear();
        }
        LJ();
    }
}
