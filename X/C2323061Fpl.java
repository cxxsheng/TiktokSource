package X;

import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323061Fpl extends IBulletLifeCycle.Base {
    public final /* synthetic */ InterfaceC2323091Fpo a;

    public C2323061Fpl(InterfaceC2323091Fpo interfaceC2323091Fpo) {
        this.a = interfaceC2323091Fpo;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        String containerId;
        IHunterView iHunterView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        InterfaceC2323091Fpo interfaceC2323091Fpo = this.a;
        HunterContext hunterContext = interfaceC2323091Fpo.getHunterContext();
        if (hunterContext == null || (iHunterView = hunterContext.LJIILL) == null || (containerId = iHunterView.getContainerId()) == null) {
            containerId = "";
        }
        interfaceC2323091Fpo.onContainerIdCallBack(containerId);
    }
}
