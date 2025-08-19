package X;

import android.os.Handler;
import com.bytedance.jarvis.trace.metrics.gc.GCMonitor;
import com.bytedance.jarvis.trace.metrics.gc.GCRecords;

/* renamed from: X.0inV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1260500inV implements Runnable {
    public final Handler a;
    public long b;
    public boolean c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c) {
            return;
        }
        GCRecords gCRecordsDumpGcRecords = GCMonitor.dumpGcRecords(GCRecords.class, true);
        if (gCRecordsDumpGcRecords != null) {
            C1261570ipE.LJFF(C1282220jMX.LJII, System.currentTimeMillis(), gCRecordsDumpGcRecords.toJson(), null);
        }
        if (!this.c) {
            long j = this.b;
            if (j > 0) {
                this.a.postDelayed(this, j);
            }
        }
    }

    public RunnableC1260500inV(long j, Handler handler) {
        this.a = handler;
        this.b = j;
    }
}
