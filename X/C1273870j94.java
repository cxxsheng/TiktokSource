package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.scalpel.protos.CrashInfoMsg;
import com.squareup.wire.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273870j94 extends AbstractC1273700j8n {
    public final int LIZLLL;
    public final PerfInfoType LJ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            CrashInfoMsg.Builder builder = new CrashInfoMsg.Builder();
            builder.crash_type = Integer.valueOf(this.LIZLLL);
            builder.crash_time = Long.valueOf(this.LIZ);
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public C1273870j94(long j, int i) {
        super(j);
        this.LIZLLL = i;
        this.LJ = PerfInfoType.TypeCrash;
    }
}
