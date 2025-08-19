package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.CompletableSubject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sZF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636060sZF implements C07VH, IRevFloatingBannerManager {
    public final InterfaceC1936107bQ a;
    public IFloatingBannerManager b;
    public final CompletableSubject c;

    @Override // X.C07VH
    public final void onStop() {
        this.b = null;
        this.c.onComplete();
    }

    @Override // X.C07VH
    public final void onStart() {
        Object objLIZJ = this.a.LIZ().LIZJ(C1936007bP.LJ);
        Intrinsics.checkNotNull(objLIZJ);
        Object objLIZJ2 = this.a.LIZ().LIZJ(C1936007bP.LIZ);
        Intrinsics.checkNotNull(objLIZJ2);
        Object objLIZJ3 = this.a.LIZ().LIZJ(C1936007bP.LIZLLL);
        Intrinsics.checkNotNull(objLIZJ3);
        this.b = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).initFloatingBannerManager((Context) objLIZJ, (C1627510sLS) objLIZJ2, (DataCenter) objLIZJ3);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager
    public final void gj(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        IFloatingBannerManager iFloatingBannerManager = this.b;
        Intrinsics.checkNotNull(iFloatingBannerManager);
        iFloatingBannerManager.gj(view);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager
    public final void v5(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        IFloatingBannerManager iFloatingBannerManager = this.b;
        Intrinsics.checkNotNull(iFloatingBannerManager);
        iFloatingBannerManager.v5(view);
    }

    public C1636060sZF(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
        this.c = new CompletableSubject();
    }

    @Override // com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager
    public final void gT0(View layer, View placeholderView, IRevFloatingBannerManager.Element reference) {
        IFloatingBannerManager.Element element;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        Intrinsics.checkNotNullParameter(reference, "reference");
        IFloatingBannerManager iFloatingBannerManager = this.b;
        Intrinsics.checkNotNull(iFloatingBannerManager);
        int i = C1636080sZH.LIZ[reference.ordinal()];
        if (i != 1) {
            if (i == 2) {
                element = IFloatingBannerManager.Element.EntryAnim;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            element = IFloatingBannerManager.Element.PublicScreen;
        }
        iFloatingBannerManager.hj(layer, placeholderView, element);
    }
}
