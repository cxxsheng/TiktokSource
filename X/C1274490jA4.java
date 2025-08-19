package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.ClusterFreqInfo;
import com.bytedance.scalpel.protos.CpuInfoMsg;
import com.bytedance.scalpel.protos.TimeStampRange;
import com.squareup.wire.Message;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274490jA4 extends AbstractC1273700j8n {
    public double LIZLLL;
    public double LJ;
    public List<C1274450jA0> LJFF;
    public List<C1274460jA1> LJI;
    public double LJII;
    public final PerfInfoType LJIIIIZZ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuInfo{usage=");
        sb.append(this.LIZLLL);
        sb.append(", speed=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append((Object) null);
        sb.append(", threadCpuInfos.size=");
        sb.append(this.LJFF.size());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            CpuInfoMsg.Builder builder = new CpuInfoMsg.Builder();
            double d = 100;
            builder.usage = Integer.valueOf((int) (this.LIZLLL * d));
            builder.speed = Integer.valueOf((int) (this.LJ * d));
            builder.system_usage = Integer.valueOf((int) (this.LJII * d));
            builder.scene = "";
            for (C1274450jA0 c1274450jA0 : this.LJFF) {
                CpuInfoMsg.ThreadCpuInfo.Builder builder2 = new CpuInfoMsg.ThreadCpuInfo.Builder();
                builder2.thread_id = Integer.valueOf(c1274450jA0.LIZ);
                builder2.thread_name = c1274450jA0.LIZIZ;
                builder2.usage = Integer.valueOf((int) (c1274450jA0.LIZJ * d));
                builder2.speed = Integer.valueOf((int) (c1274450jA0.LIZLLL * d));
                builder.thread_infos.add(builder2.build());
            }
            for (C1274460jA1 c1274460jA1 : this.LJI) {
                ClusterFreqInfo.Builder builder3 = new ClusterFreqInfo.Builder();
                builder3.name = c1274460jA1.LIZ;
                builder3.isLockFreq = Boolean.valueOf(c1274460jA1.LIZIZ);
                builder3.length = Integer.valueOf(c1274460jA1.LIZJ);
                builder3.scalingCurFreqLevel = Integer.valueOf(c1274460jA1.LIZLLL);
                builder.freq_infos.add(builder3.build());
            }
            TimeStampRange.Builder builder4 = new TimeStampRange.Builder();
            builder4.start_timestamp = Long.valueOf(this.LIZ - 30000);
            builder4.end_timestamp = Long.valueOf(this.LIZ);
            builder.time_stamp_range = builder4.build();
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public C1274490jA4(long j) {
        super(j);
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
        this.LJI = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIIZZ = PerfInfoType.TypeCpu;
    }
}
