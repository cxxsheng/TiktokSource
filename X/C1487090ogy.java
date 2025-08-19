package X;

import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487090ogy implements C07VH, C0CDL, C17W3 {
    public final MultiLinkRoomScope a;
    public final InterfaceC1642330sjM b;
    public final C0C8G c;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C0CDL
    public final C0C8G getMultiLinkComponentService() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStart() {
        IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
        if (iMultiLinkInternalService != null) {
            iMultiLinkInternalService.registerInRoomService(this);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
        if (iMultiLinkInternalService != null) {
            iMultiLinkInternalService.unregisterInRoomService();
        }
    }

    @Override // X.C0CDL
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("01-21: in roomID[");
        sb.append(this.b.getRoom().getIdStr());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1487090ogy(MultiLinkRoomScope myScope, InterfaceC1642330sjM roomDataService, C0C8G multiLinkComponentService) {
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(multiLinkComponentService, "multiLinkComponentService");
        this.a = myScope;
        this.b = roomDataService;
        this.c = multiLinkComponentService;
    }
}
