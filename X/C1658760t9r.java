package X;

import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.pinch.component.PinchControlComponent;

/* renamed from: X.0t9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658760t9r implements InterfaceC1659860tBd, InterfaceC1670850tTM {
    public final /* synthetic */ PinchControlComponent LIZ;

    @Override // X.InterfaceC1659860tBd
    public final boolean canMoveToNext() {
        IPinchViewModel iPinchViewModel = this.LIZ.j;
        if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
            return false;
        }
        boolean z = C1669350tQw.LIZ;
        if (!C1669350tQw.LIZ) {
            return true;
        }
        return false;
    }

    public C1658760t9r(PinchControlComponent pinchControlComponent) {
        this.LIZ = pinchControlComponent;
    }
}
