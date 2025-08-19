package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.PowerInfoMsg;
import com.squareup.wire.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273850j92 extends AbstractC1273700j8n {
    public float LIZLLL;
    public final PerfInfoType LJ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerInfo{batteryTemperature=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            PowerInfoMsg.Builder builder = new PowerInfoMsg.Builder();
            builder.battery_temperature = Integer.valueOf((int) (this.LIZLLL * 100));
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public C1273850j92(long j) {
        super(j);
        this.LJ = PerfInfoType.TypePower;
    }
}
