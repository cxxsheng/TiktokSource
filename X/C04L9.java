package X;

import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;

/* renamed from: X.04L9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04L9 implements InterfaceC1126604Mb {
    public final /* synthetic */ MessageStreamManager LIZ;

    public C04L9(MessageStreamManager messageStreamManager) {
        this.LIZ = messageStreamManager;
    }

    @Override // X.InterfaceC1126604Mb
    public final void LIZ(long j) {
        this.LIZ.updateStreamDelay(j);
    }
}
