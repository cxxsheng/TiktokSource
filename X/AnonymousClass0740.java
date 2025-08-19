package X;

import android.content.Context;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;

/* renamed from: X.0740, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0740 implements InterfaceC18417073c, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18417073c
    public final void LIZ(Context context) {
        PermissionUtil.jumpOverlayPermissionPage(context);
    }

    @Override // X.InterfaceC18417073c
    public final boolean LIZIZ(Context context) {
        return PermissionUtil.hasOverlayPermission(context);
    }

    @Override // X.InterfaceC18417073c
    public final boolean LIZJ(Context context) {
        return PermissionUtil.canBackgroundStart(context);
    }
}
