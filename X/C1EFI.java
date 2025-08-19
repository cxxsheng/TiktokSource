package X;

import android.net.Uri;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EFI {
    public C1EFV LIZ;
    public final C1EFJ LIZIZ = new BaseLynxClientDelegate() { // from class: X.1EFJ
        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onLoadSuccess(IKitViewService iKitViewService) {
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(2);
            }
        }

        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onLoadFailed(IKitViewService iKitViewService, String str) {
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(3);
            }
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(3);
            }
        }

        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onReceivedError(IKitViewService iKitViewService, String str) {
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(3);
            }
        }
    };
    public final C1EFA LIZJ = new BaseUriLoadDelegate() { // from class: X.1EFA
        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(1);
            }
        }

        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            C1EFV c1efv = this.a.LIZ;
            if (c1efv != null) {
                c1efv.LIZ(3);
            }
        }
    };
}
