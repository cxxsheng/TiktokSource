package X;

import android.view.Choreographer;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonFrameService;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I8K, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8K extends KryptonFrameService {
    public final InterfaceC1792430wdS LIZ;
    public Choreographer LIZIZ;
    public List<KryptonFrameService.FrameCallback> LIZJ;
    public List<KryptonFrameService.FrameCallback> LIZLLL;
    public C1I8J LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public final long LJIIIIZZ;
    public boolean LJIIIZ;
    public final Object LJIIJ;

    @Override // com.lynx.canvas.KryptonService
    public final void onDestroy() {
        Choreographer choreographer = this.LIZIZ;
        List<KryptonFrameService.FrameCallback> list = null;
        if (choreographer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
            choreographer = null;
        }
        C1I8J c1i8j = this.LJ;
        if (c1i8j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c1i8j = null;
        }
        choreographer.removeFrameCallback(c1i8j);
        List<KryptonFrameService.FrameCallback> list2 = this.LIZJ;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
        } else {
            list = list2;
        }
        list.clear();
    }

    @Override // com.lynx.canvas.KryptonService
    public final void onPause() {
        synchronized (this.LJIIJ) {
            if (this.LJIIIZ) {
                return;
            }
            this.LJIIIZ = true;
            Choreographer choreographer = this.LIZIZ;
            C1I8J c1i8j = null;
            if (choreographer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                choreographer = null;
            }
            C1I8J c1i8j2 = this.LJ;
            if (c1i8j2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c1i8j = c1i8j2;
            }
            choreographer.removeFrameCallback(c1i8j);
        }
    }

    @Override // com.lynx.canvas.KryptonService
    public final void onResume() {
        synchronized (this.LJIIJ) {
            if (!this.LJIIIZ) {
                return;
            }
            this.LJIIIZ = false;
            Choreographer choreographer = this.LIZIZ;
            C1I8J c1i8j = null;
            if (choreographer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                choreographer = null;
            }
            C1I8J c1i8j2 = this.LJ;
            if (c1i8j2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c1i8j = c1i8j2;
            }
            choreographer.postFrameCallback(c1i8j);
        }
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public final void setPreferredFramesPerSecond(long j) {
        this.LJFF = (int) j;
        this.LJI = 1000000000 / j;
        this.LJII = 0L;
    }

    public C1I8K(KryptonCanvasRenderer callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LJFF = 60;
        this.LJI = 16666666L;
        this.LJIIIIZZ = 100L;
        this.LJIIJ = new Object();
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public final void registerBeforeVSyncEndListener(KryptonFrameService.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<KryptonFrameService.FrameCallback> list = this.LIZLLL;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBeforeVSyncEndCallbacks");
            list = null;
        }
        list.add(callback);
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public final void requestVSync(KryptonFrameService.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<KryptonFrameService.FrameCallback> list = this.LIZJ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
            list = null;
        }
        list.add(callback);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1I8J] */
    @Override // com.lynx.canvas.KryptonService
    public final void onBootstrap(KryptonApp kryptonApp) {
        super.onBootstrap(kryptonApp);
        this.LJ = new Choreographer.FrameCallback() { // from class: X.1I8J
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                C1I8K c1i8k = this.a;
                synchronized (c1i8k.LJIIJ) {
                    if (c1i8k.LJIIIZ) {
                        return;
                    }
                    Choreographer choreographer = c1i8k.LIZIZ;
                    List<KryptonFrameService.FrameCallback> list = null;
                    if (choreographer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                        choreographer = null;
                    }
                    C1I8J c1i8j = c1i8k.LJ;
                    if (c1i8j == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                        c1i8j = null;
                    }
                    choreographer.postFrameCallback(c1i8j);
                    this.a.LIZ.doFrame();
                    C1I8K c1i8k2 = this.a;
                    if (c1i8k2.LJFF == 60) {
                        List<KryptonFrameService.FrameCallback> list2 = c1i8k2.LIZJ;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                            list2 = null;
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        List<KryptonFrameService.FrameCallback> list3 = this.a.LIZJ;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                            list3 = null;
                        }
                        list3.clear();
                        Iterator it = mutableList.iterator();
                        while (it.hasNext()) {
                            ((KryptonFrameService.FrameCallback) it.next()).doFrame(j);
                        }
                    } else {
                        if (c1i8k2.LJII == 0) {
                            c1i8k2.LJII = c1i8k2.LJI + j;
                        }
                        long j2 = c1i8k2.LJII;
                        if (j > j2) {
                            long j3 = c1i8k2.LJI;
                            long j4 = j2 + j3;
                            c1i8k2.LJII = j4;
                            if ((j - j4) / j3 > c1i8k2.LJIIIIZZ) {
                                c1i8k2.LJII = j3 + j;
                            }
                            List<KryptonFrameService.FrameCallback> list4 = c1i8k2.LIZJ;
                            if (list4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                                list4 = null;
                            }
                            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
                            List<KryptonFrameService.FrameCallback> list5 = this.a.LIZJ;
                            if (list5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                                list5 = null;
                            }
                            list5.clear();
                            Iterator it2 = mutableList2.iterator();
                            while (it2.hasNext()) {
                                ((KryptonFrameService.FrameCallback) it2.next()).doFrame(j);
                            }
                        }
                    }
                    List<KryptonFrameService.FrameCallback> list6 = this.a.LIZLLL;
                    if (list6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBeforeVSyncEndCallbacks");
                    } else {
                        list = list6;
                    }
                    Iterator<KryptonFrameService.FrameCallback> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().doFrame(j);
                    }
                }
            }
        };
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance()");
        this.LIZIZ = choreographer;
        this.LIZJ = new LinkedList();
        this.LIZLLL = new LinkedList();
        Choreographer choreographer2 = this.LIZIZ;
        C1I8J c1i8j = null;
        if (choreographer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
            choreographer2 = null;
        }
        C1I8J c1i8j2 = this.LJ;
        if (c1i8j2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c1i8j = c1i8j2;
        }
        choreographer2.postFrameCallback(c1i8j);
    }
}
