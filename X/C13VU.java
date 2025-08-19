package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.exception.FileNotDeleteException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.13VU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VU extends AbstractC20141513kg {
    public final File LIZ;
    public final LinkedHashMap<String, File> LIZIZ = new LinkedHashMap<>(0, 0.75f, true);
    public final ReentrantReadWriteLock.ReadLock LIZJ;
    public final ReentrantReadWriteLock.WriteLock LIZLLL;
    public final Set<C13VY> LJ;
    public volatile long LJFF;
    public volatile float LJI;
    public final C13VX LJII;
    public final TransmitThreadPoolExecutor LJIIIIZZ;
    public final C13VZ LJIIIZ;
    public final TransmitHandler LJIIJ;

    public final void LJFF() {
        QmiHandler.removeCallbacks2(this.LJIIJ, this.LJIIIZ);
        this.LJIIJ.postDelayed(this.LJIIIZ, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void LJI() {
        Preloader preloaderLIZIZ = Preloader.LIZIZ();
        preloaderLIZIZ.getClass();
        C20146313lS.LJII(new RunnableC20142913ku(preloaderLIZIZ));
        Context context = Proxy.LIZLLL;
        if (context != null) {
            if (C19842712da.LJ == null) {
                synchronized (C19842712da.class) {
                    if (C19842712da.LJ == null) {
                        C19842712da.LJ = new C19842712da(context);
                    }
                }
            }
            final C19842712da c19842712da = C19842712da.LJ;
            Map<String, C19843112de> map = c19842712da.LIZ.get(0);
            if (map != null) {
                map.clear();
            }
            c19842712da.LIZJ.execute(new Runnable() { // from class: X.12db
                public CallbackRunnable _d_p;
                public final /* synthetic */ int a = 0;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(this.a)});
                    } catch (Throwable unused) {
                    }
                }
            });
        }
        QmiHandler.removeCallbacks2(this.LJIIJ, this.LJIIIZ);
        this.LJIIIIZZ.execute(new Runnable() { // from class: X.13Vc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ(0L);
            }
        });
    }

    @Override // X.AbstractC20141513kg
    public final File LJ(String str) {
        if (this.LIZJ.tryLock()) {
            File file = this.LIZIZ.get(str);
            this.LIZJ.unlock();
            return file;
        }
        return null;
    }

    @Override // X.AbstractC20141513kg
    public final void LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            C13VX c13vx = this.LJII;
            String strLIZ = C20063913Vq.LIZ(str);
            synchronized (c13vx) {
                if (!TextUtils.isEmpty(strLIZ)) {
                    File file = new File(strLIZ);
                    if (((HashMap) c13vx.LIZ).containsKey(strLIZ) && file.exists()) {
                        ((HashMap) c13vx.LIZIZ).put(strLIZ, str);
                    } else {
                        c13vx.LIZJ.LJII(str);
                    }
                }
            }
        }
    }

    public final void LJII(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Preloader preloaderLIZIZ = Preloader.LIZIZ();
        preloaderLIZIZ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C20146313lS.LJII(new RunnableC20062013Ux(preloaderLIZIZ, str));
        }
        QmiHandler.removeCallbacks2(this.LJIIJ, this.LJIIIZ);
        this.LJIIIIZZ.execute(new Runnable() { // from class: X.13VV
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r4 = this;
                    java.lang.String r0 = r2
                    java.lang.String r3 = X.C20063913Vq.LIZ(r0)
                    X.13VU r0 = r4.b
                    java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.LIZLLL
                    r0.lock()
                    X.13VU r0 = r4.b     // Catch: java.lang.Throwable -> L7a
                    java.util.LinkedHashMap<java.lang.String, java.io.File> r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L7a
                    java.lang.Object r2 = r0.get(r3)     // Catch: java.lang.Throwable -> L7a
                    java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L7a
                    if (r2 == 0) goto L57
                    X.13VU r0 = r4.b     // Catch: java.lang.Throwable -> L7a
                    X.13VX r1 = r0.LJII     // Catch: java.lang.Throwable -> L7a
                    r0.getClass()     // Catch: java.lang.Throwable -> L7a
                    java.lang.String r0 = r2.getName()     // Catch: java.lang.Throwable -> L7a
                    boolean r0 = r1.LIZ(r0)     // Catch: java.lang.Throwable -> L7a
                    if (r0 != 0) goto L57
                    boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r2)     // Catch: java.lang.Throwable -> L7a
                    if (r0 == 0) goto L57
                    java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L7a
                    r0 = 1
                    r2.<init>(r0)     // Catch: java.lang.Throwable -> L7a
                    r2.add(r3)     // Catch: java.lang.Throwable -> L7a
                    X.13VU r0 = r4.b     // Catch: java.lang.Throwable -> L7a
                    java.util.LinkedHashMap<java.lang.String, java.io.File> r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L7a
                    r0.remove(r3)     // Catch: java.lang.Throwable -> L7a
                    X.13VU r0 = r4.b     // Catch: java.lang.Throwable -> L7a
                    X.13VX r1 = r0.LJII     // Catch: java.lang.Throwable -> L7a
                    monitor-enter(r1)     // Catch: java.lang.Throwable -> L7a
                    boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L54
                    if (r0 != 0) goto L52
                    java.util.Map<java.lang.String, java.lang.String> r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L54
                    java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> L54
                    r0.remove(r3)     // Catch: java.lang.Throwable -> L54
                L52:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
                    goto L58
                L54:
                    r0 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
                    throw r0     // Catch: java.lang.Throwable -> L7a
                L57:
                    r2 = 0
                L58:
                    X.13VU r0 = r4.b
                    java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.LIZLLL
                    r0.unlock()
                    if (r2 == 0) goto L79
                    X.13VU r0 = r4.b
                    java.util.Set<X.13VY> r0 = r0.LJ
                    java.util.Iterator r1 = r0.iterator()
                L69:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L79
                    java.lang.Object r0 = r1.next()
                    X.13VY r0 = (X.C13VY) r0
                    r0.LIZIZ(r2)
                    goto L69
                L79:
                    return
                L7a:
                    r1 = move-exception
                    X.13VU r0 = r4.b
                    java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.LIZLLL
                    r0.unlock()
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13VV.run():void");
            }
        });
    }

    @Override // X.AbstractC20141513kg
    public final void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            C13VX c13vx = this.LJII;
            synchronized (c13vx) {
                if (!TextUtils.isEmpty(str)) {
                    if (!((HashMap) c13vx.LIZIZ).containsKey(str)) {
                        Integer num = (Integer) ((HashMap) c13vx.LIZ).get(str);
                        if (num == null) {
                            ((HashMap) c13vx.LIZ).put(str, 1);
                        } else {
                            ((HashMap) c13vx.LIZ).put(str, Integer.valueOf(num.intValue() + 1));
                        }
                    } else {
                        throw new FileNotDeleteException();
                    }
                }
            }
        }
    }

    @Override // X.AbstractC20141513kg
    public final File LIZJ(String str) {
        this.LIZJ.lock();
        File file = this.LIZIZ.get(str);
        this.LIZJ.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.LIZ, str);
        this.LIZLLL.lock();
        this.LIZIZ.put(str, file2);
        this.LIZLLL.unlock();
        Iterator<C13VY> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str);
        }
        LJFF();
        return file2;
    }

    @Override // X.AbstractC20141513kg
    public final void LIZLLL(String str) {
        Integer num;
        if (!TextUtils.isEmpty(str)) {
            C13VX c13vx = this.LJII;
            synchronized (c13vx) {
                if (!TextUtils.isEmpty(str) && (num = (Integer) ((HashMap) c13vx.LIZ).get(str)) != null) {
                    if (num.intValue() == 1) {
                        ((HashMap) c13vx.LIZ).remove(str);
                        String str2 = (String) ((HashMap) c13vx.LIZIZ).get(str);
                        if (str2 != null) {
                            c13vx.LIZJ.LJII(str2);
                        }
                    } else {
                        ((HashMap) c13vx.LIZ).put(str, Integer.valueOf(num.intValue() - 1));
                    }
                }
            }
        }
    }

    public C13VU(File file) throws IOException {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZJ = reentrantReadWriteLock.readLock();
        this.LIZLLL = reentrantReadWriteLock.writeLock();
        this.LJ = Collections.newSetFromMap(new ConcurrentHashMap());
        this.LJFF = 104857600L;
        this.LJI = 0.5f;
        this.LJII = new C13VX(this);
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new ThreadFactory() { // from class: X.0H8d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DiskLruCache-cleanup-");
                sb.append(transmitThread.getId());
                ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                transmitThread.setDaemon(true);
                return transmitThread;
            }
        }, new RejectedExecutionHandler() { // from class: X.13Vb
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        });
        this.LJIIIIZZ = transmitThreadPoolExecutor;
        this.LJIIIZ = new C13VZ(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiskLruCache_<init>_handler");
        this.LJIIJ = transmitHandler;
        if (file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.LIZ = file;
            transmitThreadPoolExecutor.execute(new Runnable() { // from class: X.0HUV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C13VU c13vu = this.a;
                    c13vu.LIZLLL.lock();
                    try {
                        File[] fileArrListFiles = c13vu.LIZ.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                            final HashMap map = new HashMap(fileArrListFiles.length);
                            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                            for (File file2 : fileArrListFiles) {
                                if (file2.isFile()) {
                                    arrayList.add(file2);
                                    map.put(file2, Long.valueOf(file2.lastModified()));
                                }
                            }
                            Collections.sort(arrayList, new Comparator<File>() { // from class: X.02NQ
                                @Override // java.util.Comparator
                                public final int compare(File file3, File file4) {
                                    long jLongValue = ((Long) map.get(file3)).longValue() - ((Long) map.get(file4)).longValue();
                                    if (jLongValue < 0) {
                                        return -1;
                                    }
                                    if (jLongValue > 0) {
                                        return 1;
                                    }
                                    return 0;
                                }
                            });
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                File file3 = (File) it.next();
                                c13vu.LIZIZ.put(file3.getName(), file3);
                            }
                        }
                        c13vu.LIZLLL.unlock();
                        c13vu.LJFF();
                    } catch (Throwable th) {
                        c13vu.LIZLLL.unlock();
                        throw th;
                    }
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exists: ");
        sb.append(file.exists());
        sb.append(", isDirectory: ");
        sb.append(file.isDirectory());
        sb.append(", canRead: ");
        sb.append(file.canRead());
        sb.append(", canWrite: ");
        sb.append(file.canWrite());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dir error!  ");
        sb2.append(strRelease);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00da A[LOOP:3: B:38:0x00d4->B:40:0x00da, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(long r15) {
        /*
            r14 = this;
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r14.LIZLLL
            r0.lock()
            java.util.LinkedHashMap<java.lang.String, java.io.File> r0 = r14.LIZIZ     // Catch: java.lang.Throwable -> Lc4
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Lc4
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lc4
            r12 = 0
        L16:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc4
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> Lc4
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lc4
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Throwable -> Lc4
            long r0 = r0.length()     // Catch: java.lang.Throwable -> Lc4
            long r12 = r12 + r0
            goto L16
        L2e:
            int r0 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r0 > 0) goto L38
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r14.LIZLLL
            r0.unlock()
            return
        L38:
            float r1 = (float) r15
            float r0 = r14.LJI     // Catch: java.lang.Throwable -> Lc4
            float r1 = r1 * r0
            long r4 = (long) r1     // Catch: java.lang.Throwable -> Lc4
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> Lc4
            r2.<init>()     // Catch: java.lang.Throwable -> Lc4
            java.util.LinkedHashMap<java.lang.String, java.io.File> r0 = r14.LIZIZ     // Catch: java.lang.Throwable -> Lc2
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Lc2
            java.util.Iterator r11 = r0.iterator()     // Catch: java.lang.Throwable -> Lc2
        L4c:
            boolean r0 = r11.hasNext()     // Catch: java.lang.Throwable -> Lc2
            if (r0 == 0) goto Lac
            java.lang.Object r9 = r11.next()     // Catch: java.lang.Throwable -> Lc2
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch: java.lang.Throwable -> Lc2
            java.lang.Object r10 = r9.getValue()     // Catch: java.lang.Throwable -> Lc2
            java.io.File r10 = (java.io.File) r10     // Catch: java.lang.Throwable -> Lc2
            if (r10 == 0) goto La1
            boolean r0 = r10.exists()     // Catch: java.lang.Throwable -> Lc2
            if (r0 == 0) goto La1
            X.13VX r1 = r14.LJII     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = r10.getName()     // Catch: java.lang.Throwable -> Lc2
            boolean r0 = r1.LIZ(r0)     // Catch: java.lang.Throwable -> Lc2
            if (r0 != 0) goto La8
            long r7 = r10.length()     // Catch: java.lang.Throwable -> Lc2
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> Lc2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = r10.getAbsolutePath()     // Catch: java.lang.Throwable -> Lc2
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "-tmp"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc2
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Lc2
            boolean r0 = r10.renameTo(r6)     // Catch: java.lang.Throwable -> Lc2
            if (r0 == 0) goto La8
            r3.add(r6)     // Catch: java.lang.Throwable -> Lc2
            long r12 = r12 - r7
            java.lang.Object r0 = r9.getKey()     // Catch: java.lang.Throwable -> Lc2
            r2.add(r0)     // Catch: java.lang.Throwable -> Lc2
            goto La8
        La1:
            java.lang.Object r0 = r9.getKey()     // Catch: java.lang.Throwable -> Lc2
            r2.add(r0)     // Catch: java.lang.Throwable -> Lc2
        La8:
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 > 0) goto L4c
        Lac:
            java.util.Iterator r4 = r2.iterator()     // Catch: java.lang.Throwable -> Lc2
        Lb0:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> Lc2
            if (r0 == 0) goto Lc9
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lc2
            java.util.LinkedHashMap<java.lang.String, java.io.File> r0 = r14.LIZIZ     // Catch: java.lang.Throwable -> Lc2
            r0.remove(r1)     // Catch: java.lang.Throwable -> Lc2
            goto Lb0
        Lc2:
            r0 = move-exception
            goto Lc6
        Lc4:
            r0 = move-exception
            r2 = 0
        Lc6:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> Lef
        Lc9:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r14.LIZLLL
            r0.unlock()
            java.util.Set<X.13VY> r0 = r14.LJ
            java.util.Iterator r1 = r0.iterator()
        Ld4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le4
            java.lang.Object r0 = r1.next()
            X.13VY r0 = (X.C13VY) r0
            r0.LIZIZ(r2)
            goto Ld4
        Le4:
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor r1 = r14.LJIIIIZZ
            X.01hi r0 = new X.01hi
            r0.<init>()
            r1.execute(r0)
            return
        Lef:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r14.LIZLLL
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13VU.LJIIIIZZ(long):void");
    }
}
