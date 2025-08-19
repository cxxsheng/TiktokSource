package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.DisplayMetrics;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14TL, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14TL {
    public final LottieDrawable LIZ;
    public final DisplayMetrics LIZIZ;
    public Handler LIZJ;
    public Float LIZLLL;
    public final C14TN LJ = new Runnable() { // from class: X.14TN
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C14TL c14tl = this.a;
            Handler handler = c14tl.LIZJ;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, c14tl.LJ);
            }
            C14TL c14tl2 = this.a;
            Float f = c14tl2.LIZLLL;
            C2366711Hdy compositionLayer = c14tl2.LIZ.getCompositionLayer();
            if (f != null && compositionLayer != null) {
                synchronized (this.a.LIZ.asyncLock) {
                    compositionLayer.LJIIJ(f.floatValue());
                    try {
                    } catch (Throwable unused) {
                        boolean z = C2368421Hgj.LIZ;
                    }
                    if (this.a.LIZ.canAsyncBitmapDraw()) {
                        C14TL c14tl3 = this.a;
                        C1902770zVQ.LIZ(c14tl3.LIZ, c14tl3.LIZIZ);
                    }
                }
            }
        }
    };
    public final RunnableC1902790zVS LJFF = new Runnable() { // from class: X.0zVS
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            int iHashCode = this.a.LIZ.hashCode();
            ConcurrentHashMap<Integer, ArrayList<Bitmap>> concurrentHashMap = C0OA8.LIZ;
            if (concurrentHashMap.get(Integer.valueOf(iHashCode)) != null) {
                concurrentHashMap.remove(Integer.valueOf(iHashCode));
            }
            C1902770zVQ.LIZ.remove(Integer.valueOf(this.a.LIZ.hashCode()));
        }
    };

    public final void LIZ(ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV) {
        Handler handler;
        this.LIZLLL = Float.valueOf(choreographerFrameCallbackC2368281HgV.LJFF());
        this.LIZ.invalidateSelf();
        if (this.LIZJ == null) {
            LottieDrawable lottieDrawable = this.LIZ;
            ConcurrentHashMap<Integer, Handler> concurrentHashMap = C783540Uhh.LIZ;
            synchronized (concurrentHashMap) {
                int iHashCode = lottieDrawable.hashCode();
                if (!concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
                    int iMax = Math.max(C2367691HfY.LIZIZ, 1);
                    long j = C783540Uhh.LIZIZ;
                    C783540Uhh.LIZIZ = 1 + j;
                    int i = (int) (j % iMax);
                    ArrayList<Handler> arrayList = C783540Uhh.LIZJ;
                    if (arrayList.size() > i) {
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Handler handler2 = arrayList.get(i);
                        Intrinsics.checkExpressionValueIsNotNull(handler2, "handlers[groupId]");
                        concurrentHashMap.put(numValueOf, handler2);
                        Handler handler3 = concurrentHashMap.get(Integer.valueOf(iHashCode));
                        if (handler3 == null) {
                            Intrinsics.throwNpe();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(handler3, "workers[key]!!");
                        handler = handler3;
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("LottieWorkThread-");
                        sb.append(i);
                        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
                        ThreadMethodProxy.start(pthreadHandlerThreadV2);
                        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                        QmiHandler.setName2(transmitHandler, "LExecutor_work_handler");
                        handler = transmitHandler;
                        arrayList.add(handler);
                        concurrentHashMap.put(Integer.valueOf(iHashCode), handler);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LExecutor thread create cost: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(' ');
                        sb2.append(handler.getClass().getSimpleName());
                        String strRelease = StringBuilderCache.release(sb2);
                        C14TM c14tm = C2368341Hgb.LIZIZ;
                        if (c14tm != null) {
                            c14tm.i("LExecutor", strRelease);
                        }
                    }
                } else {
                    Handler handler4 = concurrentHashMap.get(Integer.valueOf(iHashCode));
                    if (handler4 == null) {
                        Intrinsics.throwNpe();
                    }
                    handler = handler4;
                }
            }
            this.LIZJ = handler;
        }
        this.LIZJ.post(this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14TN] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0zVS] */
    public C14TL(LottieDrawable lottieDrawable, DisplayMetrics displayMetrics) {
        this.LIZ = lottieDrawable;
        this.LIZIZ = displayMetrics;
    }
}
