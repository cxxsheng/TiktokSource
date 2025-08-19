package X;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472250oJ2 extends ShelfManagementViewModelV2 {
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2
    public final void hl1() {
        super.hl1();
        this.j.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModelV2
    public final void initData() {
        String str;
        String str2;
        Disposable disposableLJI;
        super.initData();
        OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
        if (openPlatformContextLIZ != null && (disposableLJI = AnchorCouponContextService.LJI((AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class), 2, new ALambdaS914S0100000_30(this, 935))) != null) {
            this.a.LIZ(disposableLJI);
        }
        OpenPlatformContext openPlatformContextLIZ2 = cl1().LIZ();
        String str3 = "";
        if (openPlatformContextLIZ2 != null) {
            C1472920oK7 c1472920oK7 = (C1472920oK7) openPlatformContextLIZ2.LIZIZ(C1472920oK7.class);
            ShelfMicroAppInfo shelfMicroAppInfo = this.e;
            if (shelfMicroAppInfo == null || (str2 = shelfMicroAppInfo.a) == null) {
                str2 = "";
            }
            C1472920oK7.LJI(c1472920oK7, str2);
        }
        OpenPlatformContext openPlatformContextLIZ3 = cl1().LIZ();
        if (openPlatformContextLIZ3 != null) {
            MemoryContextService memoryContextService = (MemoryContextService) openPlatformContextLIZ3.LIZIZ(MemoryContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo2 = this.e;
            if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
                str3 = str;
            }
            memoryContextService.LJI(str3);
        }
    }

    public final void jl1(Activity activity) {
        ShelfInfo value;
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShelfInfo shelfInfoLIZ = this.d;
        boolean z = false;
        if (shelfInfoLIZ != null) {
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            ArrayList arrayList = null;
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
                value = interfaceC1162704ZyZk1.getValue();
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(shelfInfoLIZ, value)) {
                if (cl1().getMemoryStatus().LIZJ() && ((list = shelfInfoLIZ.b) == null || (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || shelfCardInfo.getStatus() != 1)) {
                    List<ShelfCardInfo> list2 = shelfInfoLIZ.b;
                    if (list2 != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ShelfCardInfo shelfCardInfoLJFF = (ShelfCardInfo) obj;
                            if (i == 0) {
                                shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 1L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -8193, 7);
                            }
                            arrayList.add(shelfCardInfoLJFF);
                            i = i2;
                        }
                    }
                    z = false;
                    shelfInfoLIZ = ShelfInfo.LIZ(shelfInfoLIZ, null, arrayList, false, null, null, null, 1048573);
                }
                OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
                if (openPlatformContextLIZ != null) {
                    z = z;
                    AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class), shelfInfoLIZ, z, null, null, 14, null);
                }
            }
        }
        C1468790oDS.LIZ(z);
        this.h.setValue(Boolean.TRUE);
    }
}
