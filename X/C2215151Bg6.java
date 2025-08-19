package X;

import Y.ARunnableS383S0100000_47;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.TTPlayerConfiger;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Bg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215151Bg6 {
    public static volatile C2215151Bg6 LIZLLL;
    public final int LIZ;
    public final AtomicInteger LIZIZ;
    public final Queue<C2215161Bg7> LIZJ;

    public static C2215151Bg6 LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C2215151Bg6.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C2215151Bg6();
                }
            }
        }
        return LIZLLL;
    }

    public C2215151Bg6() {
        this.LIZ = 30000;
        AtomicInteger atomicInteger = new AtomicInteger(2);
        this.LIZIZ = atomicInteger;
        this.LIZJ = new LinkedBlockingQueue();
        int value = TTPlayerConfiger.getValue(84, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set direct buffer pool size:");
        sb.append(value);
        C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb));
        atomicInteger.set(value);
        boolean z = TTPlayerConfiger.getValue(85, 0) != 0;
        int value2 = TTPlayerConfiger.getValue(86, 30000);
        this.LIZ = value2;
        if (z && value2 > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1).scheduleWithFixedDelay(new ARunnableS383S0100000_47(this, 20), value2, value2, TimeUnit.MILLISECONDS);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create direct buffer pool, needCheckExpire:");
        sb2.append(z);
        sb2.append(", mCheckIntervalMs:");
        sb2.append(value2);
        C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb2));
    }

    public final void LIZ(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        C0IQJ.LIZJ(this, "DirectBufferPool", "start clean direct buffer");
        try {
            if (byteBuffer.isDirect()) {
                Method method = byteBuffer.getClass().getMethod("cleaner", new Class[0]);
                method.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, byteBuffer, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("clean", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.DirectBufferPool", "cle1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final ByteBuffer LIZJ(int i) {
        if (this.LIZJ.isEmpty()) {
            C0IQJ.LIZJ(this, "DirectBufferPool", "pool is empty, find match direct buffer fail");
            return null;
        }
        synchronized (this) {
            Iterator it = ((LinkedBlockingQueue) this.LIZJ).iterator();
            C2215161Bg7 c2215161Bg7 = null;
            while (it.hasNext()) {
                C2215161Bg7 c2215161Bg72 = (C2215161Bg7) it.next();
                int i2 = c2215161Bg72.LIZIZ;
                if (i2 == i) {
                    ((LinkedBlockingQueue) this.LIZJ).remove(c2215161Bg72);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find best-match direct buffer, after pool size:");
                    sb.append(((LinkedBlockingQueue) this.LIZJ).size());
                    C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb));
                    return c2215161Bg72.LIZ;
                }
                if (i2 > i) {
                    c2215161Bg7 = c2215161Bg72;
                }
            }
            if (c2215161Bg7 != null) {
                ((LinkedBlockingQueue) this.LIZJ).remove(c2215161Bg7);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("find size not-match direct buffer, after pool size:");
                sb2.append(((LinkedBlockingQueue) this.LIZJ).size());
                C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb2));
                return c2215161Bg7.LIZ;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("find match direct buffer fail, pool size:");
            sb3.append(((LinkedBlockingQueue) this.LIZJ).size());
            C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb3));
            return null;
        }
    }

    public final void LIZLLL(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        int iCapacity = byteBuffer.capacity();
        byteBuffer.clear();
        synchronized (this) {
            Iterator it = ((LinkedBlockingQueue) this.LIZJ).iterator();
            while (it.hasNext()) {
                if (((C2215161Bg7) it.next()).LIZIZ == iCapacity) {
                    LIZ(byteBuffer);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pool has similarity direct buffer, size:");
                    sb.append(((LinkedBlockingQueue) this.LIZJ).size());
                    C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb));
                    return;
                }
            }
            C2215161Bg7 c2215161Bg7 = new C2215161Bg7(byteBuffer, iCapacity);
            if (((LinkedBlockingQueue) this.LIZJ).size() < this.LIZIZ.get()) {
                if (((LinkedBlockingQueue) this.LIZJ).offer(c2215161Bg7)) {
                    c2215161Bg7.LIZJ = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("push direct buffer success, size:");
                    sb2.append(((LinkedBlockingQueue) this.LIZJ).size());
                    C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb2));
                }
            } else {
                C2215161Bg7 c2215161Bg72 = (C2215161Bg7) ((LinkedBlockingQueue) this.LIZJ).poll();
                if (c2215161Bg72 != null) {
                    LIZ(c2215161Bg72.LIZ);
                }
                if (((LinkedBlockingQueue) this.LIZJ).offer(c2215161Bg7)) {
                    c2215161Bg7.LIZJ = System.currentTimeMillis();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("push direct buffer after poll success, size:");
                    sb3.append(((LinkedBlockingQueue) this.LIZJ).size());
                    C0IQJ.LIZJ(this, "DirectBufferPool", StringBuilderCache.release(sb3));
                }
            }
        }
    }
}
