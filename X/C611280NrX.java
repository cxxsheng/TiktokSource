package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611280NrX extends ECWindowHolderBaseFragmentPresenter {
    public C611310Nra d;
    public final /* synthetic */ WindowProductVideoHangingHolder e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C611310Nra c611310Nra;
        C611310Nra c611310Nra2;
        String awemeId;
        C611310Nra c611310Nra3;
        AwemeInfo awemeInfoLIZLLL;
        BaseWindowTabViewModel baseWindowTabViewModelLIZ = C0NP6.LIZ(getQContext(), getFragment());
        boolean z = qModel instanceof C611310Nra;
        if (z) {
            c611310Nra = (C611310Nra) qModel;
        } else {
            c611310Nra = null;
        }
        this.d = c611310Nra;
        if (z && (c611310Nra2 = (C611310Nra) qModel) != null) {
            if (c611310Nra2.o) {
                C605410Ni4<Set<String>> c605410Ni4 = C608240Nmd.LJIIJJI;
                if (!z || (c611310Nra3 = (C611310Nra) qModel) == null || (awemeInfoLIZLLL = c611310Nra3.LIZLLL()) == null || (awemeId = awemeInfoLIZLLL.getAwemeId()) == null) {
                    awemeId = "";
                }
                if (baseWindowTabViewModelLIZ.cl1(c605410Ni4, awemeId)) {
                    baseWindowTabViewModelLIZ.bl1(new ALambdaS288S0300000_14(this.e, qModel, this, 35));
                }
            } else {
                baseWindowTabViewModelLIZ.bl1(new ALambdaS133S0400000_14(baseWindowTabViewModelLIZ, qModel, this.e, this, 8));
            }
        }
        if (!getView().hasOnClickListeners()) {
            C321390Cc2.LIZIZ(getView(), null, "bind_store_product_card", new ALambdaS237S0300000_14(this, baseWindowTabViewModelLIZ, this.e, 45));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hch);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, "bind_store_product_card", new ALambdaS237S0300000_14(this, baseWindowTabViewModelLIZ, this.e, 46));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611280NrX(WindowProductVideoHangingHolder windowProductVideoHangingHolder, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = windowProductVideoHangingHolder;
    }
}
