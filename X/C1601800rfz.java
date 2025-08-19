package X;

import com.bytedance.live.artist.core.CoreEngine;
import com.bytedance.live.zdanmaku.DanmakuController;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.bytedance.live.zdanmaku.pipelines.DanmakuProcessPipeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: X.0rfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601800rfz<T extends Danmaku> implements InterfaceC1602090rgS {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public boolean LIZ;
    public CoreEngine LIZIZ;
    public final InterfaceC1636200sZT LIZJ;
    public final InterfaceC1602180rgb LIZLLL;
    public final C1600820reP LJ;
    public final Map<Class<?>, AbstractC1601670rfm<?>> LJFF;
    public final DanmakuController<T> LJI;
    public final Executor LJII;

    public final void LIZIZ() {
        ia(new Runnable() { // from class: X.0rg2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DanmakuController<T> danmakuController = this.a.LJI;
                danmakuController.LIZLLL.clear();
                ((LinkedList) danmakuController.LJ).clear();
                ((LinkedBlockingDeque) danmakuController.LIZJ).clear();
            }
        });
    }

    public final void LIZLLL() {
        final DanmakuController<T> danmakuController = this.LJI;
        danmakuController.LIZIZ.post(new Runnable() { // from class: X.0rgL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DanmakuController danmakuController2 = danmakuController;
                danmakuController2.LJIIIZ = true;
                InterfaceC1602090rgS interfaceC1602090rgS = danmakuController2.LIZ;
                if (interfaceC1602090rgS != null) {
                    interfaceC1602090rgS.stop();
                }
            }
        });
    }

    public final void LJ() {
        CoreEngine coreEngine = this.LIZIZ;
        if (coreEngine != null) {
            coreEngine.LIZJ();
        }
        this.LIZIZ = null;
        this.LIZ = false;
    }

    public final void LJFF() {
        final DanmakuController<T> danmakuController = this.LJI;
        danmakuController.LIZIZ.post(new Runnable() { // from class: X.0rgK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DanmakuController danmakuController2 = danmakuController;
                danmakuController2.LJIIIZ = false;
                InterfaceC1602090rgS interfaceC1602090rgS = danmakuController2.LIZ;
                if (interfaceC1602090rgS != null) {
                    interfaceC1602090rgS.start();
                }
            }
        });
    }

    @Override // X.InterfaceC1602090rgS
    public final void stop() {
        if (!this.LIZ) {
            return;
        }
        CoreEngine coreEngine = this.LIZIZ;
        if (coreEngine != null) {
            coreEngine.LJ();
        }
        this.LIZ = false;
    }

    public final int LIZJ() {
        DanmakuController<T> danmakuController = this.LJI;
        return ((LinkedList) danmakuController.LJ).size() + ((LinkedBlockingDeque) danmakuController.LIZJ).size();
    }

    @Override // X.InterfaceC1602090rgS
    public final void start() {
        if (this.LIZ) {
            return;
        }
        if (this.LIZIZ == null) {
            DanmakuProcessPipeline danmakuProcessPipeline = new DanmakuProcessPipeline(this.LJI, this.LJFF, this.LJ);
            C1602050rgO c1602050rgO = new C1602050rgO();
            ((ArrayList) c1602050rgO.LIZ).add(danmakuProcessPipeline);
            this.LIZIZ = new CoreEngine(this.LIZLLL, this.LIZJ, new C1602170rga(c1602050rgO.LIZ), this.LJII);
        }
        CoreEngine coreEngine = this.LIZIZ;
        if (coreEngine != null) {
            coreEngine.LIZLLL();
        }
        this.LIZ = true;
    }

    @Override // X.InterfaceC1602090rgS
    public final void ia(Runnable runnable) {
        CoreEngine coreEngine = this.LIZIZ;
        if (coreEngine != null) {
            coreEngine.LIZIZ(runnable);
        }
    }

    public final void LIZ(Object obj, boolean z) {
        final DanmakuController<T> danmakuController = this.LJI;
        if (z) {
            ((LinkedBlockingDeque) danmakuController.LIZJ).addFirst(obj);
        } else {
            ((LinkedBlockingDeque) danmakuController.LIZJ).add(obj);
        }
        danmakuController.LIZIZ.post(new Runnable() { // from class: X.0rgJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1602090rgS interfaceC1602090rgS;
                DanmakuController danmakuController2 = danmakuController;
                if (!danmakuController2.LJIIIZ && (interfaceC1602090rgS = danmakuController2.LIZ) != null) {
                    interfaceC1602090rgS.start();
                }
            }
        });
    }

    public C1601800rfz(InterfaceC1636200sZT interfaceC1636200sZT, InterfaceC1602180rgb interfaceC1602180rgb, C1600820reP c1600820reP, Map map, DanmakuController danmakuController, Executor executor) {
        this.LIZJ = interfaceC1636200sZT;
        this.LIZLLL = interfaceC1602180rgb;
        this.LJ = c1600820reP;
        this.LJFF = map;
        this.LJI = danmakuController;
        this.LJII = executor;
        danmakuController.LIZ = this;
    }
}
