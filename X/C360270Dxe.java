package X;

import android.content.Context;
import android.view.ViewStub;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.widgets.ECCartErrorView;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360270Dxe extends AbstractC360950Dyk implements InterfaceC360340Dxl {
    public final ViewStub LIZIZ;
    public ECCartErrorView LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC360340Dxl
    public final void LIZ() {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJI(this.LIZ.LIZ, "ErrorView-onRetry", "", MapsKt__MapsKt.emptyMap());
        this.LIZ.LIZ.bl1("reload", null, true);
    }

    @Override // X.InterfaceC360340Dxl
    public final void LIZJ() {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJI(this.LIZ.LIZ, "ErrorView-onAdvice", "", MapsKt__MapsKt.emptyMap());
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        if (!ECSettingKeys.getEC_CART_OPT_ERROR_VIEW_ENABLE() && this.LIZJ == null) {
            C360400Dxr.LIZ.LIZLLL(new RunnableC360300Dxh(this), "initErrorView");
            ECCartErrorView eCCartErrorView = this.LIZJ;
            if (eCCartErrorView != null) {
                eCCartErrorView.setCallback(this);
            }
        }
    }

    @Override // X.InterfaceC360340Dxl
    public final void onBack() {
        DialogFragment dialogFragment;
        NewCartActivity newCartActivity;
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJI(this.LIZ.LIZ, "ErrorView-onBack", "", MapsKt__MapsKt.emptyMap());
        Context contextLIZLLL = LIZLLL();
        if ((contextLIZLLL instanceof NewCartActivity) && (newCartActivity = (NewCartActivity) contextLIZLLL) != null) {
            newCartActivity.finish();
        }
        Fragment fragment = this.LIZ.LIZJ;
        if ((fragment instanceof CartDialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C360270Dxe(C360930Dyi objectContainer, ViewStub viewStub) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = viewStub;
    }
}
