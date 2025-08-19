package X;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330461G4b implements C0T0N<C1385200m2d> {
    public final /* synthetic */ ViewOnClickListenerC2330451G4a LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ long LIZLLL;

    @Override // X.C0T0N
    public final void onSuccess(C1385200m2d c1385200m2d) {
        C1385200m2d tagListData = c1385200m2d;
        Intrinsics.checkNotNullParameter(tagListData, "tagListData");
        this.LIZ.LJFF();
        C1396570mKy c1396570mKy = this.LIZ.b;
        C1396570mKy c1396570mKy2 = null;
        if (c1396570mKy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396570mKy = null;
        }
        c1396570mKy.setShowFooter(true);
        if (this.LIZIZ) {
            C1396570mKy c1396570mKy3 = this.LIZ.b;
            if (c1396570mKy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396570mKy3 = null;
            }
            c1396570mKy3.addData(tagListData.LIZ);
        } else if (tagListData.LIZ.isEmpty()) {
            ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a = this.LIZ;
            viewOnClickListenerC2330451G4a.LIZIZ();
            DmtStatusView dmtStatusView = viewOnClickListenerC2330451G4a.h;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showEmpty();
        } else {
            C1396570mKy c1396570mKy4 = this.LIZ.b;
            if (c1396570mKy4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396570mKy4 = null;
            }
            c1396570mKy4.setData(tagListData.LIZ);
        }
        if (tagListData.LIZIZ) {
            C1396570mKy c1396570mKy5 = this.LIZ.b;
            if (c1396570mKy5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1396570mKy2 = c1396570mKy5;
            }
            c1396570mKy2.resetLoadMoreState();
        } else {
            C1396570mKy c1396570mKy6 = this.LIZ.b;
            if (c1396570mKy6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1396570mKy2 = c1396570mKy6;
            }
            c1396570mKy2.LLLLJI();
        }
        C1G4K.LJIIJJI("user", this.LIZJ, System.currentTimeMillis() - this.LIZLLL, true, this.LIZ.a.getCreationData(), Integer.valueOf(this.LIZ.a.LJJJJLI()), this.LIZ.a.LIZIZ());
    }

    @Override // X.C0T0N
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ.LIZIZ();
        DmtStatusView dmtStatusView = this.LIZ.h;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showError();
        this.LIZ.setupErrorView(errorMsg);
        C1G4K.LJIIJJI("user", this.LIZJ, System.currentTimeMillis() - this.LIZLLL, false, this.LIZ.a.getCreationData(), Integer.valueOf(this.LIZ.a.LJJJJLI()), this.LIZ.a.LIZIZ());
    }

    public C2330461G4b(ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a, boolean z, String str, long j) {
        this.LIZ = viewOnClickListenerC2330451G4a;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = j;
    }
}
