package X;

import com.bytedance.android.live.broadcastgame.api.channel.DelayType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785740UlF implements InterfaceC785790UlK {
    public final boolean LIZ;
    public final long LIZIZ;
    public final IMessage LIZJ;

    @Override // X.InterfaceC785790UlK
    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        DelayType delayType;
        if (this.LIZ) {
            delayType = DelayType.DELAY_FLOW_STREAM;
        } else {
            delayType = DelayType.NO_DELAY;
        }
        return delayType.getValue();
    }

    public C785740UlF(boolean z, long j, IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = message;
    }
}
