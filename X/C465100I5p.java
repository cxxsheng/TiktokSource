package X;

import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465100I5p {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public WorkerStatusEnum LJ;
    public Exception LJFF;

    public C465100I5p() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WorkerResult{result=");
        sb.append(this.LIZ);
        sb.append(", nextPollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", nextRetryInterval=");
        sb.append(this.LIZJ);
        sb.append(", retryCount=");
        sb.append(this.LIZLLL);
        sb.append(", workerStatusEnum=");
        sb.append(this.LJ);
        sb.append(", e=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C465100I5p(WorkerStatusEnum workerStatusEnum, long j, long j2) {
        this.LIZ = false;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = 0;
        this.LJ = workerStatusEnum;
    }
}
