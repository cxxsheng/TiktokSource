package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.RandomAccessFileWrapper;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.13l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC20144213l7 implements Callable<Void>, Runnable {
    public static final TransmitThreadPoolExecutor f = new TransmitThreadPoolExecutor(1, 10, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: X.0H8D
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video-cache-writer-");
            sb.append(transmitThread.getId());
            ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
            return transmitThread;
        }
    });
    public CallbackRunnable _d_p;
    public volatile boolean a;
    public boolean b;
    public final BlockingQueue<C20144713lC> c;
    public RandomAccessFileWrapper d;
    public RandomAccessFileWrapper.FileException e;

    @Override // java.util.concurrent.Callable
    public final Void call() throws IOException, RandomAccessFileWrapper.FileException {
        run();
        return null;
    }

    public final void LIZ() {
        if (this.b && this.c != null && this.a) {
            ((LinkedBlockingQueue) this.c).clear();
            BlockingQueue<C20144713lC> blockingQueue = this.c;
            RandomAccessFileWrapper randomAccessFileWrapper = this.d;
            C20144713lC c20144713lC = (C20144713lC) ((LinkedBlockingQueue) C20144713lC.LJFF).poll();
            if (c20144713lC == null) {
                c20144713lC = new C20144713lC();
            }
            c20144713lC.LJ = 2;
            c20144713lC.LIZ = randomAccessFileWrapper;
            ((LinkedBlockingQueue) blockingQueue).offer(c20144713lC);
            return;
        }
        RandomAccessFileWrapper randomAccessFileWrapper2 = this.d;
        if (randomAccessFileWrapper2 == null) {
            return;
        }
        randomAccessFileWrapper2.LIZ();
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException, RandomAccessFileWrapper.FileException {
        while (this.a) {
            try {
                C20144713lC c20144713lC = (C20144713lC) ((LinkedBlockingQueue) this.c).poll(1000L, TimeUnit.MILLISECONDS);
                if (c20144713lC == null) {
                    continue;
                } else {
                    int i = c20144713lC.LJ;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.a = false;
                            }
                        } else {
                            RandomAccessFileWrapper randomAccessFileWrapper = c20144713lC.LIZ;
                            if (randomAccessFileWrapper != null) {
                                randomAccessFileWrapper.LIZ();
                            }
                            this.a = false;
                        }
                    } else {
                        try {
                            RandomAccessFileWrapper randomAccessFileWrapper2 = c20144713lC.LIZ;
                            if (randomAccessFileWrapper2 != null) {
                                try {
                                    try {
                                        randomAccessFileWrapper2.LIZ.write(c20144713lC.LIZIZ, c20144713lC.LIZJ, c20144713lC.LIZLLL);
                                    } catch (IOException e) {
                                        throw new RandomAccessFileWrapper.FileException(e);
                                    }
                                } catch (RandomAccessFileWrapper.FileException e2) {
                                    c20144713lC.LIZ.LIZ();
                                    throw e2;
                                }
                            }
                        } catch (RandomAccessFileWrapper.FileException e3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("append to cache file error in network task!!! ");
                            sb.append(C13VE.LIZLLL(e3));
                            C13VE.LIZJ("CacheWriter", StringBuilderCache.release(sb), null);
                            this.a = false;
                            this.e = e3;
                            ((LinkedBlockingQueue) this.c).clear();
                            RandomAccessFileWrapper randomAccessFileWrapper3 = c20144713lC.LIZ;
                            if (randomAccessFileWrapper3 != null) {
                                randomAccessFileWrapper3.LIZ();
                                return;
                            }
                            return;
                        }
                    }
                    c20144713lC.LIZ = null;
                    c20144713lC.LJ = 0;
                    c20144713lC.LIZJ = 0;
                    c20144713lC.LIZLLL = 0;
                    ((LinkedBlockingQueue) C20144713lC.LJFF).offer(c20144713lC);
                }
            } catch (Exception e4) {
                C13VE.LIZJ("CacheWriter", C13VE.LIZLLL(e4), null);
            }
        }
    }

    public CallableC20144213l7(RandomAccessFileWrapper randomAccessFileWrapper) {
        boolean z = Proxy.LJJIIJ;
        this.b = z;
        if (z) {
            this.c = new LinkedBlockingQueue();
        }
        this.d = randomAccessFileWrapper;
        this.a = false;
    }

    public final void LIZJ(byte[] bArr, int i) throws IOException, RandomAccessFileWrapper.FileException {
        if (this.b) {
            if (this.e == null && this.a) {
                BlockingQueue<C20144713lC> blockingQueue = this.c;
                RandomAccessFileWrapper randomAccessFileWrapper = this.d;
                C20144713lC c20144713lC = (C20144713lC) ((LinkedBlockingQueue) C20144713lC.LJFF).poll();
                if (c20144713lC == null) {
                    c20144713lC = new C20144713lC();
                }
                c20144713lC.LJ = 1;
                c20144713lC.LIZ = randomAccessFileWrapper;
                byte[] bArr2 = c20144713lC.LIZIZ;
                if (bArr2 == null || bArr2.length != bArr.length) {
                    c20144713lC.LIZIZ = new byte[bArr.length];
                }
                System.arraycopy(bArr, 0, c20144713lC.LIZIZ, 0, bArr.length);
                c20144713lC.LIZJ = 0;
                c20144713lC.LIZLLL = i;
                ((LinkedBlockingQueue) blockingQueue).offer(c20144713lC);
                return;
            }
            RandomAccessFileWrapper.FileException fileException = this.e;
            if (fileException == null || this.d == null) {
                return;
            }
            this.d = null;
            throw fileException;
        }
        RandomAccessFileWrapper randomAccessFileWrapper2 = this.d;
        if (randomAccessFileWrapper2 == null) {
            return;
        }
        try {
            randomAccessFileWrapper2.LIZ.write(bArr, 0, i);
        } catch (IOException e) {
            throw new RandomAccessFileWrapper.FileException(e);
        }
    }
}
