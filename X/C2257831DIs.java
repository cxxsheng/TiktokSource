package X;

import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWFetchResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257831DIs {
    public final C19867812hd LIZ;
    public final UMGWFetchResponse LIZIZ;
    public final List<C2257821DIr> LIZJ;

    public C2257831DIs(C19867812hd httpResponse, UMGWFetchResponse originResponse, List<C2257821DIr> decodePackets) {
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        Intrinsics.checkNotNullParameter(decodePackets, "decodePackets");
        this.LIZ = httpResponse;
        this.LIZIZ = originResponse;
        this.LIZJ = decodePackets;
    }
}
