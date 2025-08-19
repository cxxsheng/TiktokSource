package X;

import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import com.ss.ugc.live.sdk.msg.replay.ReplayBufferConfig;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615880s2h implements IReplayMessageManager {
    public boolean a;
    public C1605260rlZ b;
    public final LinkedHashSet<AnonymousClass0638> c;
    public final C1DHQ d;

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void removeReplayMessageListener(AnonymousClass0638 anonymousClass0638) {
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJIIIIZZ() {
        if (!this.a) {
            return;
        }
        this.a = false;
        C1618190s6Q.LIZJ(this.d, "end replay");
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJI(AnonymousClass0638 anonymousClass0638) {
        if (anonymousClass0638 != null && this.a) {
            this.c.add(anonymousClass0638);
        }
    }

    public C1615880s2h(C1DHQ messageContext) {
        Intrinsics.checkNotNullParameter(messageContext, "messageContext");
        this.d = messageContext;
        this.c = new LinkedHashSet<>();
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJ(ReplayBufferConfig replayBufferConfig) {
        Intrinsics.checkNotNullParameter(replayBufferConfig, "replayBufferConfig");
        if (this.a) {
            return;
        }
        C1605260rlZ c1605260rlZ = this.b;
        if (c1605260rlZ != null) {
            c1605260rlZ.LIZ.clear();
        }
        this.c.clear();
        this.b = new C1605260rlZ(replayBufferConfig);
        this.a = true;
        C1618190s6Q.LIZJ(this.d, "start replay");
    }
}
