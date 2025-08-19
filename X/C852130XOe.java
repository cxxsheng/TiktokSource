package X;

import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852130XOe extends C852090XOa {
    @Override // X.C852090XOa
    public final Bundle LJJJJLI() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_coupon_valid", true);
        return bundle;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        MutableLiveData<Boolean> mutableLiveDataLLILII = PoiServiceImpl.LLJJJJLIIL().LLILII();
        if (mutableLiveDataLLILII != null) {
            mutableLiveDataLLILII.observe(this, new AObjectS158S0100000_20(this, 115));
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrDowngrade(IMusicService.class);
        if (iMusicService != null && iMusicService.LJIILL()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("notice_type", "yellow_dot");
            eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("coupon_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCouponComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCouponComponent", "onSideBarOpen", "()V", "0");
            LJJJLZIJ(true);
            return;
        }
        this.p.LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852130XOe(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        if (LJJJLIIL()) {
            eventMapBuilderNewBuilder.appendParam("notice_type", "yellow_dot");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_card_bag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCouponComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCouponComponent", "clickCoupon", "()V", "0");
        super.LJJJLL(interfaceC828980WXd, c0xf7);
    }
}
