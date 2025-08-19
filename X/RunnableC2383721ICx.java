package X;

import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1ICx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class RunnableC2383721ICx implements Runnable {
    public CallbackRunnable _d_p;
    public long a;
    public final double b;
    public final /* synthetic */ C2383741ICz c;

    @Override // java.lang.Runnable
    public void run() {
        long jNanoTime = System.nanoTime();
        if (this.c.LJIL > 0) {
            C2383741ICz c2383741ICz = this.c;
            if (c2383741ICz.LJIIZILJ > 0) {
                long j = jNanoTime - c2383741ICz.LJIL;
                C2383741ICz c2383741ICz2 = this.c;
                if (j > c2383741ICz2.LJIIZILJ && !c2383741ICz2.LJJ) {
                    this.c.LJJ = true;
                    AsyncStackHandler.sendMessageAtFrontOfQueue(this.c.LJFF(), Message.obtain(this.c.LJFF(), this.c.LJJIJIIJIL));
                    this.c.LJJI.LIZIZ("ooooooo! discover a ANR!");
                }
            }
        }
        long jNanoTime2 = System.nanoTime();
        if (this.c.LJIIIZ >= 0 && jNanoTime2 - this.c.LJIIIZ > this.c.LJIIJ) {
            C1ID3 c1id3 = this.c.LJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1: drop frame， current ");
            sb.append(jNanoTime2);
            c1id3.LIZIZ(StringBuilderCache.release(sb));
            if (this.c.LJIIIZ != this.c.LJIJJLI) {
                C2383741ICz c2383741ICz3 = this.c;
                c2383741ICz3.LJIJJLI = c2383741ICz3.LJIIIZ;
                AsyncStackHandler.postAtFrontOfQueue(this.c.LJFF(), this.c.LJJIJ);
                return;
            }
            this.c.LJJI.LIZIZ("1: drop frame， remove");
        }
    }

    public RunnableC2383721ICx(C2383741ICz c2383741ICz, double d, float f) {
        this.c = c2383741ICz;
        this.b = d;
        this.a = Math.max((long) (c2383741ICz.LJJIIJZLJL * d * f), 1L);
    }
}
