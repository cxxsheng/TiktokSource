package X;

import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWUplinkPacket;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJH {
    public long LIZ;
    public final UMGWUplinkPacket LIZIZ;
    public final Runnable LIZJ;

    public C1DJH(UMGWUplinkPacket uplinkPacket, C1DJ0 bridge, C1DJA c1dja) {
        Intrinsics.checkNotNullParameter(uplinkPacket, "uplinkPacket");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LIZIZ = uplinkPacket;
        this.LIZJ = c1dja;
    }
}
