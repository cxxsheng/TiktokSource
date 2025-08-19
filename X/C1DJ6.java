package X;

import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWUplinkPacket;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJ6, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ6 {
    public final LinkedHashMap<Long, C1DJH> LIZ = new LinkedHashMap<>();

    public final void LIZ(UMGWUplinkPacket uplinkPacket, C1DJ0 bridge, C1DJA c1dja) {
        Intrinsics.checkNotNullParameter(uplinkPacket, "uplinkPacket");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        LinkedHashMap<Long, C1DJH> linkedHashMap = this.LIZ;
        Long l = uplinkPacket.unique_id;
        Intrinsics.checkNotNullExpressionValue(l, "uplinkPacket.unique_id");
        C1DJH c1djh = new C1DJH(uplinkPacket, bridge, c1dja);
        c1djh.LIZ = System.currentTimeMillis();
        linkedHashMap.put(l, c1djh);
    }
}
