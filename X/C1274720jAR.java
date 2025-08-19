package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.GCRecord;
import com.bytedance.scalpel.protos.MemoryInfoMsg;
import com.squareup.wire.Message;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274720jAR extends AbstractC1273700j8n {
    public float LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public List<C1274730jAS> LJII;
    public List<String> LJIIIIZZ;
    public final PerfInfoType LJIIIZ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJIIIZ;
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryInfo{usedRate=");
        sb.append(this.LIZLLL);
        sb.append(", usedSize=");
        sb.append(this.LJ);
        sb.append(", blockGcCount=");
        sb.append(this.LJFF);
        sb.append(", blockGcTime=");
        sb.append(this.LJI);
        sb.append(", gcRecords.size=");
        List<C1274730jAS> list = this.LJII;
        Integer numValueOf2 = null;
        if (list == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", leakObjects.size=");
        List<String> list2 = this.LJIIIIZZ;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        }
        sb.append(numValueOf2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            MemoryInfoMsg.Builder builder = new MemoryInfoMsg.Builder();
            builder.used_rate = Integer.valueOf((int) (this.LIZLLL * 100));
            builder.used_size = Long.valueOf(this.LJ);
            List<C1274730jAS> list = this.LJII;
            if (list != null) {
                for (C1274730jAS c1274730jAS : list) {
                    GCRecord.Builder builder2 = new GCRecord.Builder();
                    builder2.gc_type = Integer.valueOf(c1274730jAS.LIZ);
                    builder2.alloc_size = Long.valueOf(c1274730jAS.LIZIZ);
                    builder2.start_time = Long.valueOf(c1274730jAS.LIZJ);
                    builder2.end_time = Long.valueOf(c1274730jAS.LIZLLL);
                    builder2.thread_name = c1274730jAS.LJ;
                    builder.gc_records.add(builder2.build());
                }
            }
            List<String> list2 = this.LJIIIIZZ;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    builder.leaked_classes.add(it.next());
                }
            }
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public C1274720jAR(long j) {
        super(j);
        this.LJIIIZ = PerfInfoType.TypeMemory;
    }
}
