package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342230kvK extends AbstractC1342250kvM<C04EG, C1342220kvJ> {
    public final C04EG a;

    @Override // X.AbstractC1342250kvM
    public final C04EG LIZLLL() {
        return this.a;
    }

    public C1342230kvK(C04EG widgetView) {
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
        this.a = widgetView;
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(Object obj) {
        String strLIZLLL;
        C1342220kvJ data = (C1342220kvJ) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C04EG c04eg = this.a;
        C0U5H c0u5hLIZJ = data.LIZJ();
        if (c0u5hLIZJ == null || (strLIZLLL = c0u5hLIZJ.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        c04eg.setText(strLIZLLL);
    }
}
