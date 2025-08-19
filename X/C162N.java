package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162N, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162N extends C162R<C162Z> implements Observer<Integer> {
    public final DmtStatusView b;
    public final /* synthetic */ C162L c;

    @Override // X.InterfaceC1858980yMn
    public final void detachView() {
        this.c.b.f.removeObserver(this);
        this.b.reset();
    }

    @Override // X.InterfaceC1858980yMn
    public final void n() {
        C162L c162l = this.c;
        c162l.b.f.observe(c162l.a, this);
        PoiViewModel poiViewModel = this.c.b;
        poiViewModel.getClass();
        IMLog.LIZIZ("im_share_location", "try load more");
        Integer value = poiViewModel.f.getValue();
        if (value != null && value.intValue() == 0) {
            AnonymousClass1622 anonymousClass1622 = poiViewModel.b;
            if (anonymousClass1622 != null) {
                PoiViewModel.Zk1(anonymousClass1622, new ALambdaS873S0100000_42(poiViewModel, 339), new ALambdaS873S0100000_42(poiViewModel, 340));
                return;
            }
            C162U c162u = poiViewModel.q;
            if (c162u == null) {
                return;
            }
            c162u.loadMore();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 0 && iIntValue != 2) {
                if (iIntValue != 4) {
                    if (iIntValue == 5) {
                        this.b.showError(false);
                        return;
                    }
                    return;
                }
                this.b.showEmpty();
                return;
            }
            this.b.showLoading();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C162N(C162L c162l, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = c162l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_a_res_0x7f0a4c8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = dmtStatusView;
        C162C.LIZ(dmtStatusView, c162l.b);
    }
}
