package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.scalpel.protos.CpuExceptionStackMsg;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.TimeStampRange;
import com.squareup.wire.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274500jA5 extends AbstractC1273700j8n {
    public final List<MethodStack> LIZLLL;
    public final PerfInfoType LJ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            CpuExceptionStackMsg.Builder builder = new CpuExceptionStackMsg.Builder();
            Iterator<MethodStack> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                builder.stacks.add(it.next());
            }
            TimeStampRange.Builder builder2 = new TimeStampRange.Builder();
            builder2.start_timestamp = Long.valueOf(this.LIZ - 30000);
            builder2.end_timestamp = Long.valueOf(this.LIZ);
            builder.time_stamp_range = builder2.build();
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public C1274500jA5(long j) {
        super(j);
        this.LIZLLL = new ArrayList();
        this.LJ = PerfInfoType.TypeCpuException;
    }
}
