package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ZHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C901260ZHd extends C901310ZHi implements C0ZI1 {
    public DmtTextLoadingLayout f;

    @Override // X.C0ZI1
    public View LIZLLL() {
        return null;
    }

    @Override // X.C901310ZHi, X.InterfaceC901450ZHw
    public void LIZIZ() {
        DmtTextLoadingLayout dmtTextLoadingLayout = this.f;
        if (dmtTextLoadingLayout != null) {
            dmtTextLoadingLayout.setVisibility(8);
        }
    }

    @Override // X.C0ZI1
    public final DmtTextLoadingLayout LJIILJJIL() {
        DmtTextLoadingLayout dmtTextLoadingLayout = this.f;
        if (dmtTextLoadingLayout == null) {
            DmtTextLoadingLayout dmtTextLoadingLayout2 = new DmtTextLoadingLayout(LJIILLIIL().LIZ, null);
            this.f = dmtTextLoadingLayout2;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextLoadingLayout2, new ViewGroup.LayoutParams(iRoundToInt, iRoundToInt));
            dmtTextLoadingLayout2.setVisibility(8);
            return dmtTextLoadingLayout2;
        }
        return dmtTextLoadingLayout;
    }

    @Override // X.C901310ZHi, X.InterfaceC901450ZHw
    public void showLoading() {
        FeedModel feedModel;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        C0ZF3 c0zf3 = LJIILLIIL().LJIILJJIL;
        if (c0zf3 != null && (feedModel = c0zf3.s) != null && (businessData = feedModel.getBusinessData()) != null && !businessData.isEmpty()) {
            DmtTextLoadingLayout dmtTextLoadingLayout = this.f;
            if (dmtTextLoadingLayout != null) {
                dmtTextLoadingLayout.setVisibility(0);
                return;
            }
            return;
        }
        super.showLoading();
    }
}
