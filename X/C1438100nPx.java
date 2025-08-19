package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.popup.LiveBasePopup;

/* renamed from: X.0nPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438100nPx extends LiveBasePopup<C1438100nPx> {
    public InterfaceC1438110nPy x;

    @Override // com.bytedance.android.livesdk.popup.LiveBasePopup
    public final void LJFF() {
    }

    public C1438100nPx() {
    }

    public C1438100nPx(Context context) {
        this.c = context;
    }

    @Override // com.bytedance.android.livesdk.popup.LiveBasePopup
    public final void LJI(View view, LiveBasePopup liveBasePopup) {
        C1438100nPx c1438100nPx = (C1438100nPx) liveBasePopup;
        InterfaceC1438110nPy interfaceC1438110nPy = this.x;
        if (interfaceC1438110nPy != null) {
            interfaceC1438110nPy.LIZ(c1438100nPx, view);
        }
    }
}
