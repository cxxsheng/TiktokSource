package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.live;

import X.C1461930o2O;
import X.C1462200o2p;
import X.InterfaceC1162704Zy;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveShelfManagementViewModel extends ShelfManagementViewModel {
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel
    public final void cl1(ShelfInfo shelfInfo) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 931));
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel
    public final void fl1(List<ShelfCardInfo> cardInfoList, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.l.setValue(Boolean.FALSE);
        super.fl1(cardInfoList, onSuccess);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel
    public final void el1(ShelfInfo shelfInfo, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        OpenPlatformContext openPlatformContextLIZ = al1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class), shelfInfo, false, new ALambdaS914S0100000_30(function0, (Function0<Unit>) 932), null, 10, null);
        }
    }
}
