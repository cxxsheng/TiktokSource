package X;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectProductTagContainerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330521G4h implements C0T0M<C2318551FiU> {
    public final /* synthetic */ SelectProductTagContainerView LIZ;

    public C2330521G4h(SelectProductTagContainerView selectProductTagContainerView) {
        this.LIZ = selectProductTagContainerView;
    }

    @Override // X.C0T0M
    public final void onSuccess(C2318551FiU c2318551FiU) {
        C2318551FiU resp = c2318551FiU;
        Intrinsics.checkNotNullParameter(resp, "resp");
        SelectProductTagContainerView.LJI(this.LIZ, resp);
        this.LIZ.a.LJJII(resp);
    }

    @Override // X.C0T0M
    public final void onFailed(int i, String statusMsg) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ.LIZJ();
        this.LIZ.LJII(i);
        ((DmtStatusView) this.LIZ.LIZ(R.id.y0f)).showError();
    }
}
