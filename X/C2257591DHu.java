package X;

import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257591DHu extends AbstractC2258091DJs<C12Z6, C1DIC> {
    public final InterfaceC19868012hf LIZJ;
    public final C1DGR LIZLLL;
    public final OnHistoryMessageListener LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014a  */
    @Override // X.AbstractC2258091DJs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C12Z6 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257591DHu.LIZJ(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2257591DHu(C1DIS id, InterfaceC19868012hf httpClient, C1DGR messageDecoder, OnHistoryMessageListener listener) {
        super(id);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(messageDecoder, "messageDecoder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = httpClient;
        this.LIZLLL = messageDecoder;
        this.LJ = listener;
    }
}
