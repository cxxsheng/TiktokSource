package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624440sGV implements C07VH, InterfaceC1624450sGW {
    public IMsgWindowService a;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMsgWindowService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        this.a = (IMsgWindowService) iServiceLJIIJ;
    }

    @Override // X.InterfaceC1624450sGW
    public final C1624420sGT cardStateDispatcher(DataCenter dataCenter) {
        IMsgWindowService iMsgWindowService = this.a;
        if (iMsgWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("original");
            iMsgWindowService = null;
        }
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = iMsgWindowService.cardStateDispatcher(dataCenter);
        Intrinsics.checkNotNullParameter(interfaceC1623930sFgCardStateDispatcher, "<this>");
        return new C1624420sGT(interfaceC1623930sFgCardStateDispatcher);
    }
}
