package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700140RRp implements C0RFV {
    public final List<InterfaceC700170RRs> LIZ;
    public final int LIZIZ;
    public final InterfaceC699930RQu LIZJ;
    public int LIZLLL;

    @Override // X.C0RFV
    public final StickerHandleResponse LIZ(C0R8K session) {
        InterfaceC699930RQu interfaceC699930RQu;
        Intrinsics.checkNotNullParameter(session, "session");
        boolean z = false;
        if (this.LIZIZ < this.LIZ.size()) {
            int i = this.LIZLLL + 1;
            this.LIZLLL = i;
            if (i <= 1) {
                z = true;
            }
            if (z) {
                C700140RRp c700140RRp = new C700140RRp(this.LIZ, this.LIZIZ + 1, this.LIZJ);
                InterfaceC700170RRs interfaceC700170RRs = this.LIZ.get(this.LIZIZ);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultStickerHandlerChain#useSticker:handler:");
                sb.append(interfaceC700170RRs);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                StickerHandleResponse stickerHandleResponseLJJIJLIJ = interfaceC700170RRs.LJJIJLIJ(c700140RRp, session);
                if (this.LIZIZ + 1 < this.LIZ.size() && c700140RRp.LIZLLL < 1 && (interfaceC699930RQu = this.LIZJ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handler:");
                    sb2.append(interfaceC700170RRs);
                    sb2.append(" must call proceed() at least once");
                    interfaceC699930RQu.w(StringBuilderCache.release(sb2));
                }
                return stickerHandleResponseLJJIJLIJ;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handler:");
            sb3.append(this.LIZ.get(this.LIZIZ - 1));
            sb3.append(" must called useSticker() exactly once");
            String strRelease = StringBuilderCache.release(sb3);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        "chain response beyond handlers size".toString();
        throw new IllegalStateException("chain response beyond handlers size");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C700140RRp(List<? extends InterfaceC700170RRs> handlerList, int i, InterfaceC699930RQu interfaceC699930RQu) {
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        this.LIZ = handlerList;
        this.LIZIZ = i;
        this.LIZJ = interfaceC699930RQu;
    }
}
