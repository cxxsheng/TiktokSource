package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.PlayerInfoMsg;
import com.squareup.wire.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273750j8s extends AbstractC1273700j8n {
    public int LIZLLL;
    public final PerfInfoType LJ;

    @Override // X.AbstractC1273700j8n
    public final PerfInfoType LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1273700j8n
    public final Message<?, ?> LIZ() {
        if (this.LIZJ == null) {
            PlayerInfoMsg.Builder builder = new PlayerInfoMsg.Builder();
            builder.buffering_duration = Integer.valueOf(this.LIZLLL);
            builder.scene = "";
            this.LIZJ = builder.build();
        }
        Message<?, ?> message = this.LIZJ;
        Intrinsics.checkNotNull(message);
        return message;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerInfo{bufferingDuration=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1273750j8s(long j) {
        super(j);
        this.LJ = PerfInfoType.TypePlayerBlock;
    }
}
