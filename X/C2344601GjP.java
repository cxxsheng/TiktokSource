package X;

import X.C2345151GkI;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1GjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344601GjP extends RecyclerView.ViewHolder implements InterfaceC2344581GjN {
    public final C282450AvQ a;

    @Override // X.InterfaceC2344581GjN
    public final void LJLLILLLL() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2344601GjP(C282450AvQ innerView) {
        super(innerView);
        Intrinsics.checkNotNullParameter(innerView, "innerView");
        this.a = innerView;
    }

    public final void h2(boolean z, boolean z2, LifecycleOwner lifecycleOwner, PageListLoadStatus pageListLoadStatus, LivePromotionListViewModel vm) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        C282450AvQ c282450AvQ = this.a;
        c282450AvQ.getClass();
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG().LIZIZ()) {
            if (z) {
                c282450AvQ.a.LIZ.setVisibility(8);
                c282450AvQ.b.LIZ.setVisibility(0);
                c282450AvQ.b.LIZ(lifecycleOwner, pageListLoadStatus, vm);
                return;
            }
            if (z2) {
                c282450AvQ.a.LIZ.setVisibility(0);
                c282450AvQ.b.LIZ.setVisibility(8);
                C287070B6w c287070B6w = c282450AvQ.a;
                c287070B6w.getClass();
                if (c287070B6w.LIZJ) {
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c287070B6w.LIZ, R.id.kjh);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ECPromotionListHintBannerView eCPromotionListHintBannerView = (ECPromotionListHintBannerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                c287070B6w.LIZIZ = eCPromotionListHintBannerView;
                if (eCPromotionListHintBannerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                    eCPromotionListHintBannerView = null;
                }
                eCPromotionListHintBannerView.setRoomId(vm.gl1().getRoomId());
                C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344631GjS.class), new ALambdaS935S0100000_51(c287070B6w, 97));
                C2308241FGp.LIZ(vm, lifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder.LivePromotionListHeaderHintBarItem$init$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C2345151GkI) obj).LJFF;
                    }
                }, new ALambdaS523S0200000_51(c287070B6w, vm, 9));
                c287070B6w.LIZJ = true;
                return;
            }
            c282450AvQ.a.LIZ.setVisibility(8);
            c282450AvQ.b.LIZ.setVisibility(8);
            return;
        }
        c282450AvQ.a.LIZ.setVisibility(8);
        c282450AvQ.b.LIZ.setVisibility(0);
        c282450AvQ.b.LIZ(lifecycleOwner, pageListLoadStatus, vm);
    }
}
