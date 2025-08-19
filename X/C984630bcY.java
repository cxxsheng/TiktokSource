package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984630bcY extends AbstractC982700bZR {
    public final Map<String, Long> j;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        MutableLiveData<C982910bZm> mutableLiveData;
        MutableLiveData<C982910bZm> mutableLiveData2;
        MutableLiveData<C982910bZm> mutableLiveData3;
        MutableLiveData<C982910bZm> mutableLiveData4;
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.a.LJIJI;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData4 = nearbyC2BridgeViewModel.l) != null) {
            mutableLiveData4.observe(this.d, new C507660Jon(new ALambdaS907S0100000_23(this, 231)));
        }
        if (this.a.LIZIZ.LIZ == FeedTab.RECOMMEND.getTabId()) {
            NearbyC2BridgeViewModel nearbyC2BridgeViewModel2 = this.a.LJIJI;
            if (nearbyC2BridgeViewModel2 != null && (mutableLiveData3 = nearbyC2BridgeViewModel2.e) != null) {
                mutableLiveData3.observe(this.d, new C507660Jon(new ALambdaS907S0100000_23(this, 232)));
            }
            NearbyC2BridgeViewModel nearbyC2BridgeViewModel3 = this.a.LJIJI;
            if (nearbyC2BridgeViewModel3 != null && (mutableLiveData2 = nearbyC2BridgeViewModel3.k) != null) {
                mutableLiveData2.observe(this.d, new C507660Jon(new ALambdaS907S0100000_23(this, 233)));
            }
            NearbyC2BridgeViewModel nearbyC2BridgeViewModel4 = this.a.LJIJI;
            if (nearbyC2BridgeViewModel4 != null && (mutableLiveData = nearbyC2BridgeViewModel4.j) != null) {
                mutableLiveData.observe(this.d, new C507660Jon(new ALambdaS907S0100000_23(this, 234)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C984630bcY(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new HashMap();
    }
}
