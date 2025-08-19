package X;

import android.os.SystemClock;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsRunnable;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* renamed from: X.1A51, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A51 {
    public String LIZ;
    public final Set<Request> LIZIZ = new CopyOnWriteArraySet();
    public int LIZJ = -1;
    public final Lock LIZLLL;
    public final Condition LJ;
    public final Set<Request> LJFF;
    public int LJI;
    public final Lock LJII;
    public final Map<Runnable, Executor> LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final int LIZ() {
        int i = this.LJIIIZ;
        if (i <= 0) {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        int i2 = this.LJIIJ;
        if (i2 <= 0) {
            i2 = 3000;
        }
        if (i >= i2 || ((CopyOnWriteArraySet) this.LJFF).size() + ((CopyOnWriteArraySet) this.LIZIZ).size() <= 8) {
            return 0;
        }
        return new Random().nextInt((i2 - i) + 1) + i;
    }

    public C1A51() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZLLL = reentrantLock;
        this.LJ = reentrantLock.newCondition();
        this.LJFF = new CopyOnWriteArraySet();
        this.LJI = -1;
        this.LJII = new ReentrantReadWriteLock().writeLock();
        this.LJIIIIZZ = new ConcurrentHashMap();
        this.LJIIIZ = LivePhotoEditExperiments.DEFAULT;
        this.LJIIJ = 3000;
        this.LJIIJJI = 100;
    }

    public final void LIZJ() {
        ((ReentrantLock) this.LIZLLL).lock();
        try {
            this.LJ.signalAll();
            ((ReentrantLock) this.LIZLLL).unlock();
            this.LJII.lock();
            try {
                final int iLIZ = 0;
                for (Map.Entry entry : ((ConcurrentHashMap) this.LJIIIIZZ).entrySet()) {
                    final Runnable runnable = (Runnable) entry.getKey();
                    final Executor executor = (Executor) entry.getValue();
                    int i = this.LJIIJJI;
                    if (i <= 0) {
                        iLIZ = LIZ();
                    } else {
                        iLIZ += i;
                    }
                    final long j = iLIZ;
                    C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D(j) { // from class: X.1A50
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.d.LJII.lock();
                            try {
                                if (((ConcurrentHashMap) this.d.LJIIIIZZ).containsKey(runnable)) {
                                    Runnable runnable2 = runnable;
                                    if (runnable2 instanceof SsRunnable) {
                                        RetrofitMetrics retrofitMetrics = ((SsRunnable) runnable2).getRetrofitMetrics();
                                        retrofitMetrics.stateDelayTime = System.currentTimeMillis() - retrofitMetrics.delayStartTimeStamp;
                                        retrofitMetrics.randomSendTime = iLIZ;
                                    }
                                    executor.execute(runnable);
                                    ((ConcurrentHashMap) this.d.LJIIIIZZ).remove(runnable);
                                }
                            } finally {
                                this.d.LJII.unlock();
                            }
                        }
                    });
                }
                this.LJII.unlock();
                ((CopyOnWriteArraySet) this.LJFF).clear();
                ((CopyOnWriteArraySet) this.LIZIZ).clear();
            } catch (Throwable th) {
                this.LJII.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            ((ReentrantLock) this.LIZLLL).unlock();
            throw th2;
        }
    }

    public final void LIZIZ(String str, JSONObject jSONObject) {
        this.LIZJ = jSONObject.optInt("sync_req_delay_max_count", -1);
        this.LJI = jSONObject.optInt("async_req_delay_max_count", -1);
        this.LJIIIZ = jSONObject.optInt("random_send_lbound_ms", LivePhotoEditExperiments.DEFAULT);
        this.LJIIJ = jSONObject.optInt("random_send_ubound_ms", 3000);
        this.LJIIJJI = jSONObject.optInt("sparse_send_interval_ms", 100);
        this.LIZ = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[Catch: Exception -> 0x006b, all -> 0x0078, TryCatch #0 {Exception -> 0x006b, blocks: (B:5:0x000f, B:8:0x001c, B:10:0x004e, B:12:0x0054, B:13:0x0058, B:14:0x005f), top: B:22:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.retrofit2.client.Request r7, boolean r8, boolean r9, long r10) {
        /*
            r6 = this;
            java.util.concurrent.locks.Lock r0 = r6.LIZLLL
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.lock()
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto L81
            if (r8 != 0) goto L1c
            java.util.Set<com.bytedance.retrofit2.client.Request> r0 = r6.LIZIZ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            int r1 = r0.size()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            int r0 = r6.LIZJ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            if (r1 < r0) goto L1c
            goto L81
        L1c:
            long r4 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.Set<com.bytedance.retrofit2.client.Request> r0 = r6.LIZIZ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r0.add(r7)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            com.bytedance.retrofit2.RetrofitMetrics r2 = r7.getMetrics()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.Set<com.bytedance.retrofit2.client.Request> r0 = r6.LIZIZ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            int r0 = r0.size()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            long r0 = (long) r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r2.syncDelayCount = r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            com.bytedance.retrofit2.RetrofitMetrics r1 = r7.getMetrics()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.lang.String r0 = r6.LIZ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r1.delayStateName = r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            com.bytedance.retrofit2.RetrofitMetrics r1 = r7.getMetrics()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r0 = 1
            r1.delayedWithState = r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.concurrent.locks.Condition r1 = r6.LJ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r1.await(r10, r0)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            if (r9 == 0) goto L5f
            int r3 = r6.LIZ()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            if (r3 <= 0) goto L58
            long r0 = (long) r3     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
        L58:
            com.bytedance.retrofit2.RetrofitMetrics r2 = r7.getMetrics()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            long r0 = (long) r3     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            r2.randomSendTime = r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
        L5f:
            com.bytedance.retrofit2.RetrofitMetrics r2 = r7.getMetrics()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            long r0 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            long r0 = r0 - r4
            r2.stateDelayTime = r0     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L78
            goto L81
        L6b:
            r4 = move-exception
            java.lang.String r3 = "c.b.ttn.pri7.RequestDelayController"
            java.lang.String r2 = "requestBlockingDelay"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L78
            goto L81
        L78:
            r1 = move-exception
            java.util.concurrent.locks.Lock r0 = r6.LIZLLL
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            throw r1
        L81:
            java.util.concurrent.locks.Lock r0 = r6.LIZLLL
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A51.LJ(com.bytedance.retrofit2.client.Request, boolean, boolean, long):void");
    }

    public final boolean LIZLLL(final Request request, boolean z, final long j, final Runnable runnable, final Executor executor) {
        if (j <= 0) {
            return false;
        }
        if (!z && ((CopyOnWriteArraySet) this.LJFF).size() >= this.LJI) {
            return false;
        }
        ((ConcurrentHashMap) this.LJIIIIZZ).put(runnable, executor);
        ((CopyOnWriteArraySet) this.LJFF).add(request);
        request.getMetrics().delayStartTimeStamp = SystemClock.uptimeMillis();
        request.getMetrics().delayStateName = this.LIZ;
        request.getMetrics().asyncDelayCount = ((CopyOnWriteArraySet) this.LJFF).size();
        request.getMetrics().delayedWithState = true;
        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D(j) { // from class: X.1A58
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.d.LJII.lock();
                try {
                    if (((ConcurrentHashMap) this.d.LJIIIIZZ).containsKey(runnable)) {
                        executor.execute(runnable);
                        ((ConcurrentHashMap) this.d.LJIIIIZZ).remove(runnable);
                        request.getMetrics().stateDelayTime = SystemClock.uptimeMillis() - request.getMetrics().delayStartTimeStamp;
                    }
                } finally {
                    this.d.LJII.unlock();
                }
            }
        });
        return true;
    }
}
