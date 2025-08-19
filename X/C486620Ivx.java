package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Ivx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486620Ivx {
    public final BdpAppContext LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public volatile boolean LIZLLL;
    public long LJ = -1;
    public final GroupConfig LJFF = BdpTask.produceGroup(1);
    public final List<InterfaceC486690Iw4> LJI = new CopyOnWriteArrayList();
    public final RunnableC486660Iw1 LJII = new Runnable() { // from class: X.0Iw1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            final C486620Ivx c486620Ivx = this.a;
            c486620Ivx.getClass();
            AppBrandLogger.i("ForeBackgroundManager", "onBackgroundOverLimitTime");
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.group(c486620Ivx.LJFF);
            builder.onOWN();
            builder.runnable(new Runnable() { // from class: X.0Iw2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (c486620Ivx) {
                        C486620Ivx c486620Ivx2 = c486620Ivx;
                        if ((!c486620Ivx2.LIZIZ) && !c486620Ivx2.LIZLLL) {
                            AppBrandLogger.i("ForeBackgroundManager", "notifyOnBackgroundOverLimitTime");
                            Iterator it = ((CopyOnWriteArrayList) c486620Ivx.LJI).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC486690Iw4) it.next()).onBackgroundOverLimitTime();
                            }
                        }
                    }
                }
            });
            builder.build().start();
        }
    };
    public final RunnableC486630Ivy LJIIIIZZ = new Runnable() { // from class: X.0Ivy
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C486620Ivx c486620Ivx = this.a;
            if ((!c486620Ivx.LIZIZ) && !c486620Ivx.LIZLLL) {
                if (((MiniAppStatusService) this.a.LIZ.getService(MiniAppStatusService.class)).isOpenedSchema()) {
                    AppBrandLogger.i("ForeBackgroundManager", "The littleapp has entered the background for more than a limited time.，But he was kept alive for openSchema.，Will not be killed.");
                    return;
                }
                try {
                    Boolean boolIsInJumpList = C483820IrR.LIZIZ().isInJumpList(this.a.LIZ.getAppInfo().getAppId());
                    if (boolIsInJumpList != null && boolIsInJumpList.booleanValue()) {
                        AppBrandLogger.i("ForeBackgroundManager", "The littleapp has entered the background for more than a limited time.，But he was kept alive for jumplist.，Will not be killed.");
                        return;
                    }
                } catch (IpcException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "isinjuli", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                    BdpLogger.e("InnerHostProcessBridge", "isInJumpList ipc fail", e);
                }
                AppBrandLogger.i("ForeBackgroundManager", "notifyBackgroundOverKillTime");
                BdpAppContext bdpAppContext = this.a.LIZ;
                if (bdpAppContext != null) {
                    ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1, ExitReason.BACKGROUND_KILL, "");
                    return;
                }
                return;
            }
            AppBrandLogger.i("ForeBackgroundManager", "not is background or pauseBackgroundOverLimitTIme");
        }
    };

    public final void LIZ() {
        AppBrandLogger.i("ForeBackgroundManager", "pauseBackgroundOverLimitTimeStrategy mPauseBackgroundOverLimitTimeStrategy", Boolean.valueOf(this.LIZLLL));
        this.LIZLLL = true;
        BdpPool.cancelRunnable(this.LJII);
    }

    public final void LIZJ() {
        AppBrandLogger.i("ForeBackgroundManager", "resumeBackgroundOverLimitTimeStrategy mPauseBackgroundOverLimitTimeStrategy", Boolean.valueOf(this.LIZLLL));
        this.LIZLLL = false;
    }

    public final void LJ() {
        AppBrandLogger.d("ForeBackgroundManager", "setGoingBackground", Boolean.TRUE);
        this.LIZJ = true;
    }

    public final void LIZLLL() {
        AppBrandLogger.i("ForeBackgroundManager", "resumeBackgroundOverLimitTimeStrategy mPauseBackgroundOverLimitTimeStrategy", Boolean.valueOf(this.LIZLLL));
        this.LIZLLL = false;
        BdpPool.postMain(5000L, this.LJII);
        BdpPool.postMain(ResidentMemoryManager.INSTANCE.getMiniGameKillTimeThreshold(), this.LJIIIIZZ);
    }

    public final void LJFF(InterfaceC486690Iw4 interfaceC486690Iw4) {
        if (interfaceC486690Iw4 == null) {
            return;
        }
        ((CopyOnWriteArrayList) this.LJI).remove(interfaceC486690Iw4);
    }

    public final void LIZIZ(InterfaceC486690Iw4 interfaceC486690Iw4) {
        if (interfaceC486690Iw4 != null && !((CopyOnWriteArrayList) this.LJI).contains(interfaceC486690Iw4)) {
            ((CopyOnWriteArrayList) this.LJI).add(interfaceC486690Iw4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Iw1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Ivy] */
    public C486620Ivx(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }
}
