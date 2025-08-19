package X;

import android.view.View;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470860oGn extends AbstractC1471070oH8<C1470830oGk> {
    public final C0QS7 k;

    @Override // X.AbstractC1471070oH8
    public final boolean l2() {
        C1473310oKk c1473310oKk = C1473310oKk.LIZIZ;
        return C1473310oKk.LIZIZ.LJII();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean m2() {
        C1473310oKk c1473310oKk = C1473310oKk.LIZIZ;
        return C1473310oKk.LIZIZ.LJIIIIZZ();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean o2() {
        C1473310oKk c1473310oKk = C1473310oKk.LIZIZ;
        return C1473310oKk.LIZIZ.LJ();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean h2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1470830oGk cardInfo = (C1470830oGk) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.a.LIZJ(false);
    }

    @Override // X.AbstractC1471070oH8
    public final String j2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1470830oGk cardInfo = (C1470830oGk) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.LIZJ(null);
    }

    @Override // X.AbstractC1471070oH8
    public final String k2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1470830oGk cardInfo = (C1470830oGk) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.a.LJIIIIZZ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1470860oGn(View itemView, C0QS7 callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // X.AbstractC1471070oH8
    public final void i2(CommonProductLabelLayout labelLayout, InterfaceC1471260oHR interfaceC1471260oHR) {
        C1470830oGk cardInfo = (C1470830oGk) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(labelLayout, "labelLayout");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        List<ProductLabelInfo> listLIZIZ = C1469990oFO.LIZIZ(cardInfo.a, cardInfo.b);
        if (!listLIZIZ.isEmpty()) {
            labelLayout.LJIJJLI(listLIZIZ);
            labelLayout.setVisibility(0);
        } else {
            labelLayout.setVisibility(8);
        }
    }
}
