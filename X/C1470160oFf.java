package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470160oFf {
    public final /* synthetic */ C639570Ow4 LIZ;
    public final OpenPlatformContext LIZIZ;
    public HybridDialog LIZJ;

    public final void LIZ() {
        long cardId;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        ((AudienceLaunchContextService) this.LIZIZ.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(MountedMiniAppSource.ToolbarDirectMicroApp, MapsKt__MapsKt.emptyMap());
        AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) this.LIZIZ.LIZIZ(AudienceShelfInfoService.class);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            cardId = shelfCardInfo.getCardId();
        } else {
            cardId = 0;
        }
        audienceShelfInfoService.LJIIJ(2, cardId);
    }

    public C1470160oFf(OpenPlatformContext openPlatformContext) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.LIZ = new C639570Ow4();
        this.LIZIZ = openPlatformContext;
    }
}
