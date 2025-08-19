package X;

import android.os.Bundle;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;

/* renamed from: X.0exJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112820exJ implements InterfaceC1111910evq {
    public final /* synthetic */ BaseShoppingWidgetAction LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.InterfaceC1111910evq
    public final void LIZ(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW;
        this.LIZ.n.LIZ(bundle);
        C1110470etW c1110470etW = this.LIZ.c;
        if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
            interfaceC1112950exW.LIZ(BaseDesktopWidgetAction.LJJIII(bundle, this.LIZIZ, true));
        }
    }

    @Override // X.InterfaceC1111910evq
    public final void LIZIZ(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW;
        C1110470etW c1110470etW = this.LIZ.c;
        if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
            interfaceC1112950exW.LIZIZ(BaseDesktopWidgetAction.LJJIII(bundle, this.LIZIZ, true));
        }
    }

    @Override // X.InterfaceC1111910evq
    public final void LIZJ(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW;
        C1110470etW c1110470etW = this.LIZ.c;
        if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
            interfaceC1112950exW.LIZJ(BaseDesktopWidgetAction.LJJIII(bundle, this.LIZIZ, true));
        }
    }

    @Override // X.InterfaceC1111910evq
    public final void LIZLLL(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW;
        C1110470etW c1110470etW = this.LIZ.c;
        if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
            interfaceC1112950exW.LIZLLL(BaseDesktopWidgetAction.LJJIII(bundle, this.LIZIZ, true));
        }
    }

    public C1112820exJ(BaseShoppingWidgetAction baseShoppingWidgetAction, String str) {
        this.LIZ = baseShoppingWidgetAction;
        this.LIZIZ = str;
    }
}
