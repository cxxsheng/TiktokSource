package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431830nFq implements InterfaceC1424630n4E {
    @Override // X.InterfaceC1424630n4E
    public final void LIZ(final C1425210n5A chain) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        Intrinsics.checkNotNullParameter(chain, "chain");
        final C1431870nFu c1431870nFu = (C1431870nFu) C1431410nFA.LIZIZ(chain.LIZJ, chain.LIZLLL, C1431870nFu.class);
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432340nGf liveComposerPresenter = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().getLiveComposerPresenter();
        InterfaceC1433100nHt interfaceC1433100nHtLJIILL = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().LJIILL();
        final Sticker sticker = chain.LJ;
        if (liveComposerPresenter.H4(sticker)) {
            LIZIZ(c1431870nFu, chain, sticker);
            return;
        }
        sticker.setDownloading(true);
        if (c1431870nFu != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1431870nFu.e.LIZ(c1431870nFu, C1431870nFu.i[0])) != null) {
            interfaceC1616790s4A.LIZ(sticker);
        }
        interfaceC1433100nHtLJIILL.LIZJ(chain.LIZLLL, sticker, new C1433110nHu() { // from class: X.0nFr
            @Override // X.C1433110nHu, X.InterfaceC1436370nNA
            public final void LIZJ() {
                InterfaceC1616790s4A interfaceC1616790s4A2;
                C1431870nFu c1431870nFu2 = c1431870nFu;
                C1425210n5A c1425210n5A = chain;
                Sticker sticker2 = sticker;
                sticker2.setDownloading(false);
                sticker2.setDownloaded(false);
                if (c1431870nFu2 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) c1431870nFu2.f.LIZ(c1431870nFu2, C1431870nFu.i[1])) != null) {
                    interfaceC1616790s4A2.LIZ(sticker2);
                }
                c1425210n5A.LIZ();
            }

            @Override // X.InterfaceC1436370nNA
            public final void LIZLLL(Sticker sticker2) {
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                C1431830nFq.LIZIZ(c1431870nFu, chain, sticker2);
            }
        });
    }

    public static final void LIZIZ(C1431870nFu c1431870nFu, C1425210n5A c1425210n5A, Sticker sticker) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        sticker.setDownloading(false);
        sticker.setDownloaded(true);
        if (c1431870nFu != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1431870nFu.f.LIZ(c1431870nFu, C1431870nFu.i[1])) != null) {
            interfaceC1616790s4A.LIZ(sticker);
        }
        c1425210n5A.getClass();
        c1425210n5A.LJ = sticker;
        c1425210n5A.LIZ();
    }
}
