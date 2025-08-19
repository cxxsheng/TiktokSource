package com.byted.mgl.merge.ext.engine.krypton.canvas;

import android.view.Choreographer;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonFrameService;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LynxKryptonFrameServiceImpl extends KryptonFrameService {
    public final LynxKryptonDoFrameCallback callback;
    public final boolean isSc;
    public List<KryptonFrameService.FrameCallback> mBeforeVSyncEndCallbacks;
    public List<KryptonFrameService.FrameCallback> mCallbacks;
    public Choreographer mChoreographer;
    public Choreographer.FrameCallback mDelegate;
    public int mFPS;
    public long mFPSIntervalNanos;
    public final Object mLock;
    public long mNextRenderNanos;
    public boolean mPaused;

    @Override // com.lynx.canvas.KryptonService
    public void onDestroy() {
        Choreographer choreographer = this.mChoreographer;
        List<KryptonFrameService.FrameCallback> list = null;
        if (choreographer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
            choreographer = null;
        }
        Choreographer.FrameCallback frameCallback = this.mDelegate;
        if (frameCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            frameCallback = null;
        }
        choreographer.removeFrameCallback(frameCallback);
        List<KryptonFrameService.FrameCallback> list2 = this.mCallbacks;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
        } else {
            list = list2;
        }
        list.clear();
    }

    @Override // com.lynx.canvas.KryptonService
    public void onPause() {
        synchronized (this.mLock) {
            if (this.mPaused) {
                return;
            }
            this.mPaused = true;
            Choreographer choreographer = this.mChoreographer;
            Choreographer.FrameCallback frameCallback = null;
            if (choreographer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                choreographer = null;
            }
            Choreographer.FrameCallback frameCallback2 = this.mDelegate;
            if (frameCallback2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                frameCallback = frameCallback2;
            }
            choreographer.removeFrameCallback(frameCallback);
        }
    }

    @Override // com.lynx.canvas.KryptonService
    public void onResume() {
        synchronized (this.mLock) {
            if (!this.mPaused) {
                return;
            }
            this.mPaused = false;
            Choreographer choreographer = this.mChoreographer;
            Choreographer.FrameCallback frameCallback = null;
            if (choreographer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                choreographer = null;
            }
            Choreographer.FrameCallback frameCallback2 = this.mDelegate;
            if (frameCallback2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                frameCallback = frameCallback2;
            }
            choreographer.postFrameCallback(frameCallback);
        }
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public void setPreferredFramesPerSecond(long j) {
        this.mFPS = (int) j;
        this.mFPSIntervalNanos = 1000000000 / j;
        this.mNextRenderNanos = 0L;
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public void registerBeforeVSyncEndListener(KryptonFrameService.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<KryptonFrameService.FrameCallback> list = this.mBeforeVSyncEndCallbacks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBeforeVSyncEndCallbacks");
            list = null;
        }
        list.add(callback);
    }

    @Override // com.lynx.canvas.KryptonFrameService
    public void requestVSync(KryptonFrameService.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<KryptonFrameService.FrameCallback> list = this.mCallbacks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
            list = null;
        }
        list.add(callback);
    }

    @Override // com.lynx.canvas.KryptonService
    public void onBootstrap(KryptonApp kryptonApp) {
        super.onBootstrap(kryptonApp);
        this.mDelegate = new Choreographer.FrameCallback() { // from class: com.byted.mgl.merge.ext.engine.krypton.canvas.LynxKryptonFrameServiceImpl.onBootstrap.1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                LynxKryptonFrameServiceImpl lynxKryptonFrameServiceImpl = LynxKryptonFrameServiceImpl.this;
                synchronized (lynxKryptonFrameServiceImpl.mLock) {
                    if (lynxKryptonFrameServiceImpl.mPaused) {
                        return;
                    }
                    Choreographer choreographer = lynxKryptonFrameServiceImpl.mChoreographer;
                    List<KryptonFrameService.FrameCallback> list = null;
                    if (choreographer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
                        choreographer = null;
                    }
                    Choreographer.FrameCallback frameCallback = lynxKryptonFrameServiceImpl.mDelegate;
                    if (frameCallback == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                        frameCallback = null;
                    }
                    choreographer.postFrameCallback(frameCallback);
                    LynxKryptonFrameServiceImpl.this.callback.doFrame();
                    LynxKryptonFrameServiceImpl lynxKryptonFrameServiceImpl2 = LynxKryptonFrameServiceImpl.this;
                    if (lynxKryptonFrameServiceImpl2.mFPS == 60 && !lynxKryptonFrameServiceImpl2.isSc) {
                        List<KryptonFrameService.FrameCallback> list2 = lynxKryptonFrameServiceImpl2.mCallbacks;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                            list2 = null;
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        List<KryptonFrameService.FrameCallback> list3 = LynxKryptonFrameServiceImpl.this.mCallbacks;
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
                        long j2 = j - lynxKryptonFrameServiceImpl2.mNextRenderNanos;
                        if (j2 >= 0) {
                            long j3 = lynxKryptonFrameServiceImpl2.mFPSIntervalNanos;
                            lynxKryptonFrameServiceImpl2.mNextRenderNanos = (j - (j2 % j3)) + j3;
                            List<KryptonFrameService.FrameCallback> list4 = lynxKryptonFrameServiceImpl2.mCallbacks;
                            if (list4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCallbacks");
                                list4 = null;
                            }
                            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
                            List<KryptonFrameService.FrameCallback> list5 = LynxKryptonFrameServiceImpl.this.mCallbacks;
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
                    List<KryptonFrameService.FrameCallback> list6 = LynxKryptonFrameServiceImpl.this.mBeforeVSyncEndCallbacks;
                    if (list6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBeforeVSyncEndCallbacks");
                    } else {
                        list = list6;
                    }
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((KryptonFrameService.FrameCallback) it3.next()).doFrame(j);
                    }
                }
            }
        };
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance()");
        this.mChoreographer = choreographer;
        this.mCallbacks = new LinkedList();
        this.mBeforeVSyncEndCallbacks = new LinkedList();
        Choreographer choreographer2 = this.mChoreographer;
        Choreographer.FrameCallback frameCallback = null;
        if (choreographer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChoreographer");
            choreographer2 = null;
        }
        Choreographer.FrameCallback frameCallback2 = this.mDelegate;
        if (frameCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            frameCallback = frameCallback2;
        }
        choreographer2.postFrameCallback(frameCallback);
    }

    public LynxKryptonFrameServiceImpl(LynxKryptonDoFrameCallback callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.isSc = z;
        this.mFPS = 60;
        this.mFPSIntervalNanos = 16666666L;
        this.mLock = new Object();
    }
}
