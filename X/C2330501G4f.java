package X;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330501G4f implements C0T0N<C1385200m2d> {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ ViewOnClickListenerC2330451G4a LIZIZ;

    @Override // X.C0T0N
    public final void onSuccess(C1385200m2d c1385200m2d) {
        C1385200m2d tagListData = c1385200m2d;
        Intrinsics.checkNotNullParameter(tagListData, "tagListData");
        C1396570mKy c1396570mKy = null;
        if (this.LIZ) {
            C1396570mKy c1396570mKy2 = this.LIZIZ.b;
            if (c1396570mKy2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396570mKy2 = null;
            }
            c1396570mKy2.addData(tagListData.LIZ);
        } else {
            C1396570mKy c1396570mKy3 = this.LIZIZ.b;
            if (c1396570mKy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396570mKy3 = null;
            }
            c1396570mKy3.setData(tagListData.LIZ);
        }
        ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a = this.LIZIZ;
        C1396570mKy c1396570mKy4 = viewOnClickListenerC2330451G4a.b;
        if (c1396570mKy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396570mKy4 = null;
        }
        Collection collection = c1396570mKy4.f3277m;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        if (collection.isEmpty()) {
            viewOnClickListenerC2330451G4a.LIZIZ();
            DmtStatusView dmtStatusView = viewOnClickListenerC2330451G4a.h;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showEmpty();
        } else {
            viewOnClickListenerC2330451G4a.LJFF();
        }
        if (tagListData.LIZIZ) {
            C1396570mKy c1396570mKy5 = this.LIZIZ.b;
            if (c1396570mKy5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1396570mKy = c1396570mKy5;
            }
            c1396570mKy.resetLoadMoreState();
            return;
        }
        C1396570mKy c1396570mKy6 = this.LIZIZ.b;
        if (c1396570mKy6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1396570mKy = c1396570mKy6;
        }
        c1396570mKy.LLLLJI();
    }

    public C2330501G4f(boolean z, ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a) {
        this.LIZ = z;
        this.LIZIZ = viewOnClickListenerC2330451G4a;
    }

    @Override // X.C0T0N
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZIZ.LIZIZ();
        DmtStatusView dmtStatusView = this.LIZIZ.h;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showError();
        this.LIZIZ.setupErrorView(errorMsg);
    }
}
