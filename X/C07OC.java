package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.paidlive.PaidLivePresenter;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.PaidLiveTicketSaleManager;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OC implements C07NQ, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07NQ
    public final C07P7 LIZJ() {
        return NewPaidLiveUtils.LIZ;
    }

    @Override // X.C07NQ
    public final void LIZLLL() {
    }

    @Override // X.C07NQ
    public final C1613806Dl LIZ() {
        return new C1613806Dl();
    }

    @Override // X.C07NQ
    public final C07NS LIZIZ() {
        return new C07NS();
    }

    @Override // X.C07NQ
    public final IPaidLivePresenter createPaidLivePresenter() {
        return new PaidLivePresenter();
    }

    @Override // X.C07NQ
    public final ViewModel createPaidLiveTicketSaleManager(C07OB roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new PaidLiveTicketSaleManager(roomContext, dataCenter);
    }
}
