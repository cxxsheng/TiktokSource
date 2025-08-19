package X;

import Y.ARunnableS383S0100000_47;
import android.media.AudioTrack;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.TTPlayerConfiger;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Bfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215071Bfy {
    public static volatile C2215071Bfy LJ;
    public final int LIZ;
    public final AtomicInteger LIZIZ;
    public final Queue<C2215121Bg3> LIZJ;
    public final int LIZLLL;

    public C2215071Bfy() {
        this.LIZ = 30000;
        AtomicInteger atomicInteger = new AtomicInteger(3);
        this.LIZIZ = atomicInteger;
        this.LIZJ = new LinkedBlockingQueue();
        int value = TTPlayerConfiger.getValue(50, 20);
        this.LIZLLL = value;
        TTPlayerConfiger.getValue(51, 0);
        int value2 = TTPlayerConfiger.getValue(47, 3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioTrackPool log: set audioTrack pool size:");
        sb.append(value2);
        C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb));
        atomicInteger.set(value2);
        boolean z = TTPlayerConfiger.getValue(81, 0) != 0;
        int value3 = TTPlayerConfiger.getValue(82, 30000);
        this.LIZ = value3;
        if (z && value3 > 0) {
            long j = value3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1).scheduleWithFixedDelay(new ARunnableS383S0100000_47(this, 19), j, j, TimeUnit.MILLISECONDS);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AudioTrackPool log: maxUsedCount:");
        sb2.append(value);
        sb2.append(", poolSize:");
        sb2.append(atomicInteger.get());
        sb2.append(", needCheckExpire:");
        sb2.append(z);
        sb2.append(", checkIntervalMs:");
        sb2.append(value3);
        StringBuilderCache.release(sb2);
    }

    public final void LIZJ(final AudioTrack audioTrack) {
        if (audioTrack != null) {
            C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: release AudioTrack task:" + audioTrack);
            try {
                C1A16.LIZ(new Runnable() { // from class: X.0w4O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        audioTrack.flush();
                        audioTrack.release();
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AudioTrackPool", "releaseAudioTrack", "java/lang/Throwable", ProfileManager.VERSION);
                C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: create close thread fail: " + th);
                audioTrack.flush();
                audioTrack.release();
            }
        }
    }

    public final int LIZIZ(C2215121Bg3 c2215121Bg3, float f) throws IllegalStateException {
        AudioTrack audioTrack;
        AudioTrack audioTrack2 = c2215121Bg3.LIZ;
        if (audioTrack2 == null) {
            C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: audioTrack is null!");
            return 0;
        }
        int i = c2215121Bg3.LJI + 1;
        c2215121Bg3.LJI = i;
        if (i > this.LIZLLL) {
            C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: usedCount > maxUsedCount.");
            return -1;
        }
        if (audioTrack2.getPlayState() != 2) {
            c2215121Bg3.LIZ.pause();
        }
        c2215121Bg3.LIZ.flush();
        if (f != 1.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTrackPool log: reset volume, before: ");
            sb.append(f);
            C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb));
            c2215121Bg3.LIZ.setVolume(1.0f);
        }
        int value = TTPlayerConfiger.getValue(47, 3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AudioTrackPool log: set audioTrack pool size:");
        sb2.append(value);
        C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb2));
        this.LIZIZ.set(value);
        synchronized (this) {
            Iterator it = ((LinkedBlockingQueue) this.LIZJ).iterator();
            while (it.hasNext()) {
                C2215121Bg3 c2215121Bg32 = (C2215121Bg3) it.next();
                if (c2215121Bg32.LIZIZ == c2215121Bg3.LIZIZ && c2215121Bg32.LIZJ == c2215121Bg3.LIZJ && c2215121Bg32.LIZLLL == c2215121Bg3.LIZLLL && c2215121Bg32.LJ == c2215121Bg3.LJ && c2215121Bg32.LJFF == c2215121Bg3.LJFF) {
                    C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: pool has similarity audioTrack.");
                    return -1;
                }
            }
            if (((LinkedBlockingQueue) this.LIZJ).size() < this.LIZIZ.get()) {
                if (((LinkedBlockingQueue) this.LIZJ).offer(c2215121Bg3)) {
                    c2215121Bg3.LJII = System.currentTimeMillis();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("AudioTrackPool log: pushback AudioTrack success! AudioTrack: ");
                    sb3.append(c2215121Bg3.LIZ);
                    sb3.append(", poolSize: ");
                    sb3.append(((LinkedBlockingQueue) this.LIZJ).size());
                    sb3.append(", usedCount:");
                    sb3.append(c2215121Bg3.LJI);
                    C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb3));
                }
                audioTrack = null;
            } else {
                audioTrack = ((C2215121Bg3) ((LinkedBlockingQueue) this.LIZJ).poll()).LIZ;
                if (((LinkedBlockingQueue) this.LIZJ).offer(c2215121Bg3)) {
                    c2215121Bg3.LJII = System.currentTimeMillis();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AudioTrackPool log: pushback AudioTrack success after poll! AudioTrack: ");
                    sb4.append(c2215121Bg3.LIZ);
                    sb4.append(", poolSize: ");
                    sb4.append(((LinkedBlockingQueue) this.LIZJ).size());
                    sb4.append(", usedCount:");
                    sb4.append(c2215121Bg3.LJI);
                    C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb4));
                }
            }
            if (audioTrack != null) {
                LIZJ(audioTrack);
            }
            return 0;
        }
    }

    public final C2215121Bg3 LIZ(int i, int i2, int i3, int i4, int i5) {
        C2215121Bg3 c2215121Bg3;
        C2215121Bg3 c2215121Bg32;
        if (this.LIZJ.isEmpty()) {
            C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: trackPool is empty!");
            return null;
        }
        synchronized (this) {
            Iterator it = ((LinkedBlockingQueue) this.LIZJ).iterator();
            c2215121Bg3 = null;
            while (true) {
                if (it.hasNext()) {
                    c2215121Bg32 = (C2215121Bg3) it.next();
                    if (c2215121Bg32.LIZIZ == i && c2215121Bg32.LIZJ == i2 && c2215121Bg32.LIZLLL == i3 && c2215121Bg32.LJ == i4) {
                        if (c2215121Bg32.LJFF == i5) {
                            ((LinkedBlockingQueue) this.LIZJ).remove(c2215121Bg32);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AudioTrackPool log: find best-matched AudioTrack:");
                            sb.append(c2215121Bg32.LIZ);
                            C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb));
                            break;
                        }
                        c2215121Bg3 = c2215121Bg32;
                    }
                } else {
                    c2215121Bg32 = null;
                    if (c2215121Bg3 != null) {
                        ((LinkedBlockingQueue) this.LIZJ).remove(c2215121Bg3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AudioTrackPool log: find find sampleNumber-unmatched AudioTrack:");
                        sb2.append(c2215121Bg3.LIZ);
                        C0IQJ.LIZJ(this, "AudioTrackPool", StringBuilderCache.release(sb2));
                    }
                }
            }
            c2215121Bg3 = c2215121Bg32;
        }
        if (c2215121Bg3 != null) {
            if (c2215121Bg3.LIZ.getPlayState() == 2) {
                return c2215121Bg3;
            }
            LIZJ(c2215121Bg3.LIZ);
        }
        C0IQJ.LIZJ(this, "AudioTrackPool", "AudioTrackPool log: find best-matched AudioTrack fail");
        return null;
    }
}
