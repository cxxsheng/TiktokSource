package X;

import com.ss.ugc.live.sdk.message.data.PayloadItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DIK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DIK {
    public final long LIZ;
    public C1DIL LIZIZ;
    public boolean LIZJ;
    public final InterfaceC2257751DIk LIZLLL;

    public C1DIK(PayloadItem subscribePayload, InterfaceC2257751DIk interfaceC2257751DIk) {
        Intrinsics.checkNotNullParameter(subscribePayload, "subscribePayload");
        this.LIZLLL = interfaceC2257751DIk;
        this.LIZ = subscribePayload.getSeqId();
    }
}
