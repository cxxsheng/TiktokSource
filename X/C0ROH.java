package X;

import Y.AComparatorS69S0000000_16;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROH implements InterfaceC700170RRs, StickerViewStateListener {
    public C700330RSi a;
    public final List<InterfaceC699420ROv> b = new ArrayList();

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public final void LIZ(InterfaceC699420ROv handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!((ArrayList) this.b).contains(handler)) {
            ((ArrayList) this.b).add(handler);
        }
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS69S0000000_16(21));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC699420ROv) it.next()).LIZ(stickerView);
        }
        C700330RSi c700330RSi = this.a;
        if (c700330RSi != null) {
            LIZJ(c700330RSi);
        }
    }

    public final void LIZJ(C700330RSi c700330RSi) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC699420ROv) it.next()).LIZJ();
        }
        Iterator it2 = ((ArrayList) this.b).iterator();
        while (it2.hasNext() && !((InterfaceC699420ROv) it2.next()).LIZIZ(c700330RSi)) {
        }
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
        if (session instanceof C700330RSi) {
            C700330RSi c700330RSi = (C700330RSi) session;
            LIZJ(c700330RSi);
            this.a = c700330RSi;
        } else {
            this.a = null;
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                ((InterfaceC699420ROv) it.next()).LIZJ();
            }
        }
        return stickerHandleResponseLIZ;
    }
}
