package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.presenter.handler.StickerHandlerPriority;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700180RRt implements InterfaceC700170RRs, InterfaceC692400Qz5 {
    public final int a;
    public final boolean b;
    public final CopyOnWriteArrayList<InterfaceC700170RRs> c = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return StickerHandlerPriority.LOOP_CHAIN_STICKER_PRIORITY.getPriority();
    }

    @Override // X.InterfaceC692400Qz5
    public final void LLLLLJLJLL(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.c.remove(handler);
    }

    @Override // X.InterfaceC692400Qz5
    public final void c(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!this.c.contains(handler)) {
            this.c.add(handler);
        }
    }

    public final void LIZ(C0R8K c0r8k) {
        for (InterfaceC700170RRs interfaceC700170RRs : CollectionsKt__ReversedViewsKt.asReversedMutable(this.c)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChainStickerHandler#onStickerChosen:handler:");
            sb.append(interfaceC700170RRs);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            interfaceC700170RRs.LJJIJLIJ(C700210RRw.LIZ, c0r8k);
        }
    }

    public C700180RRt(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        String string;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChainStickerHandler#onStickerChosen:session:");
        if (this.b) {
            string = session.LIZIZ();
        } else {
            string = session.toString();
        }
        sb.append(string);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LIZ(session);
                } else {
                    Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(this.c).iterator();
                    while (it.hasNext()) {
                        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS541S0200000_16((InterfaceC700170RRs) it.next(), session, 93));
                    }
                }
                return stickerHandleResponseLIZ;
            }
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS576S0200000_51(this, session, 72));
            return stickerHandleResponseLIZ;
        }
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS541S0200000_16(this, session, 92));
        return stickerHandleResponseLIZ;
    }
}
