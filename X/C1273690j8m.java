package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.FPSInfoMsg;
import com.squareup.wire.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273690j8m extends AbstractC1273700j8n {
    public float LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public final PerfInfoType LJIIIIZZ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            FPSInfoMsg.Builder builder = new FPSInfoMsg.Builder();
            builder.fps = Integer.valueOf((int) (this.LIZLLL * 100));
            builder.duration = Integer.valueOf(this.LJ);
            builder.dropped_count = Integer.valueOf(this.LJFF);
            builder.refresh_rate = Integer.valueOf(this.LJI);
            builder.scene = this.LJII;
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FpsInfo{fps=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", droppedCount=");
        sb.append(this.LJFF);
        sb.append(", refreshRate=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1273690j8m(long j) {
        super(j);
        this.LJII = "";
        this.LJIIIIZZ = PerfInfoType.TypeFps;
    }
}
