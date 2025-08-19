package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.preview;

import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468790oDS;
import X.C1472920oK7;
import X.InterfaceC1162704Zy;
import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewShelfManagementViewModel extends ShelfManagementViewModel {
    public final void gl1(Function0<Unit> function0) {
        OpenPlatformContext openPlatformContextLIZ = al1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorShelfContextService anchorShelfContextService = (AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class);
            ShelfInfo shelfInfo = this.d;
            if (shelfInfo == null) {
                return;
            }
            AnchorShelfContextService.modifyShelf$default(anchorShelfContextService, shelfInfo, false, new ALambdaS914S0100000_30(function0, (Function0<Unit>) 934), null, 10, null);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel
    public final void cl1(ShelfInfo shelfInfo) {
        int iValueOf;
        int iIntValue;
        String str;
        String str2;
        Disposable disposableLJI;
        String str3 = "";
        if (shelfInfo != null) {
            List<ShelfCardInfo> list = shelfInfo.b;
            if (list == null || !list.isEmpty()) {
                this.d = shelfInfo;
                this.e = shelfInfo.a;
                this.g.setValue(shelfInfo.b);
                MutableLiveData<Integer> mutableLiveData = this.f;
                List<ShelfCardInfo> list2 = shelfInfo.b;
                if (list2 != null) {
                    iValueOf = Integer.valueOf(list2.size());
                } else {
                    iValueOf = 0;
                }
                mutableLiveData.setValue(iValueOf);
                MutableLiveData<Boolean[]> mutableLiveData2 = this.j;
                Integer value = this.f.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                Boolean[] boolArr = new Boolean[iIntValue];
                for (int i = 0; i < iIntValue; i++) {
                    boolArr[i] = Boolean.FALSE;
                }
                mutableLiveData2.setValue(boolArr);
                OpenPlatformContext openPlatformContextLIZ = al1().LIZ();
                if (openPlatformContextLIZ != null && (disposableLJI = AnchorCouponContextService.LJI((AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class), 2, new ALambdaS914S0100000_30(this, 933))) != null) {
                    this.a.LIZ(disposableLJI);
                }
                OpenPlatformContext openPlatformContextLIZ2 = al1().LIZ();
                if (openPlatformContextLIZ2 != null) {
                    C1472920oK7 c1472920oK7 = (C1472920oK7) openPlatformContextLIZ2.LIZIZ(C1472920oK7.class);
                    ShelfMicroAppInfo shelfMicroAppInfo = this.e;
                    if (shelfMicroAppInfo == null || (str2 = shelfMicroAppInfo.a) == null) {
                        str2 = "";
                    }
                    C1472920oK7.LJI(c1472920oK7, str2);
                }
                OpenPlatformContext openPlatformContextLIZ3 = al1().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    MemoryContextService memoryContextService = (MemoryContextService) openPlatformContextLIZ3.LIZIZ(MemoryContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo2 = this.e;
                    if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
                        str3 = str;
                    }
                    memoryContextService.LJI(str3);
                    return;
                }
                return;
            }
        }
        OpenPlatformContext openPlatformContextLIZ4 = al1().LIZ();
        if (openPlatformContextLIZ4 != null) {
            ((AnchorShelfContextService) openPlatformContextLIZ4.LIZIZ(AnchorShelfContextService.class)).offShelf("", null);
        }
        this.h.setValue(Boolean.TRUE);
    }

    public final void hl1(Activity activity) {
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
                if (al1().getMemoryStatus().LIZJ() && ((list = shelfInfoLIZ.b) == null || (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || shelfCardInfo.getStatus() != 1)) {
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
                OpenPlatformContext openPlatformContextLIZ = al1().LIZ();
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
