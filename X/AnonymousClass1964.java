package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;

/* renamed from: X.1964, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1964 extends ILynxClientDelegate.Base {
    public boolean a;
    public boolean b;

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadFailed(IKitViewService iKitViewService, String str) {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(IKitViewService iKitViewService, String str) {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadSuccess(IKitViewService iKitViewService) {
        this.b = true;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageStart(IKitViewService iKitViewService, String str) {
        this.a = false;
        this.b = false;
    }
}
