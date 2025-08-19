package X;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0IJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C468830IJy {
    public HandlerThread LIZ;
    public HandlerC468800IJv LIZIZ;
    public Lock LIZJ;
    public Parcel LIZLLL;
    public HandlerC468820IJx LJ;
    public Lock LJFF;
    public Parcel LJI;
    public boolean LJII;
    public List<Condition> LJIIIIZZ;
    public final TTVideoEngineImpl LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final /* synthetic */ TTVideoEngineImpl LJIIL;

    public final boolean LIZIZ() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        if (this.LIZIZ == null) {
            return false;
        }
        HandlerC468820IJx handlerC468820IJx = this.LJ;
        if (handlerC468820IJx != null && handlerC468820IJx.getLooper() != null && ThreadMethodProxy.getLooperThread(getLooper()) != null && !ThreadMethodProxy.isAlive(ThreadMethodProxy.getLooperThread(getLooper()))) {
            TTVideoEngineLog.w(this.LJIIL.LJ(), "main looper thread is not alive, return false");
            return false;
        }
        if (Looper.myLooper() != null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = Looper.myLooper();
        } else {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        HandlerC468820IJx handlerC468820IJx2 = this.LJ;
        if (handlerC468820IJx2 != null && handlerC468820IJx2.getLooper() != looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) {
            return true;
        }
        if (this.LJ != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = this.LJIIL.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mainHandler looper:");
            sb.append(getLooper());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        return false;
    }

    public final void LIZJ(int i) {
        LJ(i, 0, 0, null);
    }

    public final void LJIIIZ(Runnable runnable) {
        HandlerC468800IJv handlerC468800IJv;
        if (LIZ(false)) {
            if (this.LJIIIZ.o3.LIZIZ != 5 && (handlerC468800IJv = this.LIZIZ) != null) {
                handlerC468800IJv.post(runnable);
                return;
            }
            return;
        }
        runnable.run();
    }

    public final boolean LIZ(boolean z) {
        if (this.LJII && z) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = this.LJIIL.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mIsHandlingMainMsg return false, thread:");
                sb.append(ThreadMethodProxy.getLooperThread(Looper.myLooper()));
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            return false;
        }
        Lock lock = this.LIZJ;
        if (lock != null) {
            ((ReentrantLock) lock).lock();
            if (this.LIZIZ != null && Looper.myLooper() != getLooper()) {
                ((ReentrantLock) this.LIZJ).unlock();
                return true;
            }
            ((ReentrantLock) this.LIZJ).unlock();
        }
        return false;
    }

    public final void LJIIL(IVideoModel iVideoModel) {
        if (this.LJ != null) {
            HashMap map = new HashMap();
            Condition conditionNewCondition = ((ReentrantLock) this.LJFF).newCondition();
            Message messageObtainMessage = obtainMessage(411, 0, 0);
            map.put("paramObj", iVideoModel);
            map.put("msgCond", conditionNewCondition);
            try {
                try {
                    ((ReentrantLock) this.LJFF).lock();
                    this.LJII = true;
                    messageObtainMessage.obj = map;
                    messageObtainMessage.sendToTarget();
                    conditionNewCondition.await();
                    this.LJII = false;
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv13", "senmailoo1me", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        }
    }

    public C468830IJy(TTVideoEngineImpl tTVideoEngineImpl, TTVideoEngineImpl tTVideoEngineImpl2) {
        this.LJIIL = tTVideoEngineImpl;
        this.LJIIIZ = tTVideoEngineImpl2;
    }

    public final void LIZLLL(int i, int i2) {
        LJ(i, i2, 0, null);
    }

    public final boolean LJIIJ(int i, long j) {
        return LJIIJJI(j, null, i, 0, 0);
    }

    public final void LJ(int i, int i2, int i3, Object obj) {
        LJFF(i, i2, i3, obj, null);
    }

    public final void LJII(int i, int i2, int i3, Object obj) {
        LJIIIIZZ(i, i2, i3, obj, null);
    }

    public final void LJFF(int i, int i2, int i3, Object obj, Object obj2) {
        LJI(i, obj, i2, obj2, i3, null);
    }

    public final void LJIIIIZZ(int i, int i2, int i3, Object obj, Object obj2) {
        if (this.LJ != null) {
            HashMap map = new HashMap();
            map.put("paramObj", obj);
            if (obj2 != null) {
                map.put("paramObj1", obj2);
            }
            Message messageObtainMessage = obtainMessage(i, i2, i3);
            messageObtainMessage.obj = map;
            messageObtainMessage.sendToTarget();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd A[PHI: r7
      0x00bd: PHI (r7v2 boolean) = (r7v1 boolean), (r7v3 boolean) binds: [B:31:0x00ac, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(long r10, java.lang.Object r12, int r13, int r14, int r15) {
        /*
            r9 = this;
            java.lang.String r6 = "handle message "
            com.ss.ttvideoengine.TTVideoEngineImpl r0 = r9.LJIIIZ
            X.0IKE r0 = r0.o3
            int r0 = r0.LIZIZ
            r8 = 0
            r1 = 5
            if (r0 == r1) goto Lcf
            X.0IJv r5 = r9.LIZIZ
            if (r5 == 0) goto Lcf
            java.util.concurrent.locks.Lock r0 = r9.LIZJ
            if (r0 == 0) goto Lcf
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.concurrent.locks.Lock r0 = r9.LIZJ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            java.util.concurrent.locks.Condition r2 = r0.newCondition()
            android.os.Message r4 = r5.obtainMessage(r13, r14, r15)
            java.lang.String r0 = "paramObj"
            r3.put(r0, r12)
            java.lang.String r0 = "msgCond"
            r3.put(r0, r2)
            r7 = 1
            java.util.concurrent.locks.Lock r0 = r9.LIZJ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            r0.lock()     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            com.ss.ttvideoengine.TTVideoEngineImpl r0 = r9.LJIIIZ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            X.0IKE r0 = r0.o3     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            int r0 = r0.LIZIZ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            if (r0 == r1) goto Lae
            java.util.List<java.util.concurrent.locks.Condition> r0 = r9.LJIIIIZZ     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            r0.add(r2)     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            r4.obj = r3     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            r4.sendToTarget()     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            r3 = 0
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 <= 0) goto L89
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            boolean r0 = r2.await(r10, r0)     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            if (r0 != 0) goto L8e
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasMessages2(r5, r13)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            if (r0 == 0) goto L8e
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            if (r0 == 0) goto L82
            com.ss.ttvideoengine.TTVideoEngineImpl r0 = r9.LJIIL     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            java.lang.String r4 = r0.LJ()     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            r3.<init>(r6)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            r3.append(r13)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            java.lang.String r0 = " timeout "
            r3.append(r0)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            r3.append(r10)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            java.lang.String r0 = r3.toString()     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r4, r0)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
        L82:
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r5, r13)     // Catch: java.lang.InterruptedException -> L86 java.lang.Throwable -> Lbf
            goto L8d
        L86:
            r6 = move-exception
            r7 = 0
            goto L98
        L89:
            r2.await()     // Catch: java.lang.InterruptedException -> L97 java.lang.Throwable -> Lbf
            goto L8e
        L8d:
            r7 = 0
        L8e:
            com.ss.ttvideoengine.TTVideoEngineImpl r0 = r9.LJIIIZ
            X.0IKE r0 = r0.o3
            int r0 = r0.LIZIZ
            if (r0 != r1) goto Lbd
            goto Lae
        L97:
            r6 = move-exception
        L98:
            java.lang.String r5 = "c.s.tt.ttv13"
            java.lang.String r4 = "senengme"
            java.lang.String r3 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r3, r0)     // Catch: java.lang.Throwable -> Lbf
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)     // Catch: java.lang.Throwable -> Lbf
            com.ss.ttvideoengine.TTVideoEngineImpl r0 = r9.LJIIIZ
            X.0IKE r0 = r0.o3
            int r0 = r0.LIZIZ
            if (r0 != r1) goto Lbd
        Lae:
            java.util.List<java.util.concurrent.locks.Condition> r0 = r9.LJIIIIZZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r2)
            java.util.concurrent.locks.Lock r0 = r9.LIZJ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            return r8
        Lbd:
            r8 = r7
            goto Lae
        Lbf:
            r1 = move-exception
            java.util.List<java.util.concurrent.locks.Condition> r0 = r9.LJIIIIZZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r2)
            java.util.concurrent.locks.Lock r0 = r9.LIZJ
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            throw r1
        Lcf:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468830IJy.LJIIJJI(long, java.lang.Object, int, int, int):boolean");
    }

    public final void LJI(int i, Object obj, int i2, Object obj2, int i3, Object obj3) {
        HandlerC468800IJv handlerC468800IJv;
        if (this.LJIIIZ.o3.LIZIZ != 5 && (handlerC468800IJv = this.LIZIZ) != null) {
            HashMap map = new HashMap();
            map.put("paramObj", obj);
            if (obj2 != null) {
                map.put("paramObj1", obj2);
            }
            if (obj3 != null) {
                map.put("paramObj2", obj3);
            }
            Message messageObtainMessage = handlerC468800IJv.obtainMessage(i, i2, i3);
            messageObtainMessage.obj = map;
            messageObtainMessage.sendToTarget();
        }
    }
}
