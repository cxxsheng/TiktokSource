package X;

import android.content.Context;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchIconMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164080gHz {
    public Context LIZ;
    public String LIZIZ;
    public SearchIntermediateViewModel LIZJ;

    public final void LIZ(PhotoSearchIconMobEvent<?> photoSearchIconMobEvent) {
        String strLJJJJZ;
        String str;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(this.LIZ);
        } else {
            strLJJJJZ = null;
        }
        photoSearchIconMobEvent.LJJIJIIJI(strLJJJJZ);
        SearchIntermediateViewModel searchIntermediateViewModel = this.LIZJ;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            str = "search_result_page";
        } else {
            str = "search_middle_page";
        }
        photoSearchIconMobEvent.LJJI("current_page", str);
        Intrinsics.checkNotNull(photoSearchIconMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.PhotoSearchIconMobEvent");
        if (Intrinsics.areEqual(strLJJJJZ, "search_order_center")) {
            photoSearchIconMobEvent.LJJJLL(this.LIZIZ);
        }
    }
}
