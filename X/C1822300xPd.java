package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.IXrFloatwindowService;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.bytedance.android.xr.floating.XrFloatingWindowParam;
import com.bytedance.android.xr.floating.XrFloatingWindowView;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822300xPd implements IXrFloatwindowService {
    public static final C1822300xPd LIZ = new C1822300xPd();

    @Override // com.bytedance.android.xr.floating.IXrFloatwindowService
    public final boolean hasFloatWindowPermission() {
        return C19590911e4.LJFF(XQContext.INSTANCE.getContextSecurity());
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatwindowService
    public final void requestFloatWindowPermission(PermissionRequestCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1820910xNO.LJIIIZ(XQContext.INSTANCE.getContextSecurity(), "", "", false, callback);
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatwindowService
    public final IXrFloatWindow createXrFloatWindow(XrFloatingWindowParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (hasFloatWindowPermission()) {
            return new XrFloatingWindow(XQContext.INSTANCE.getContextSecurity(), params);
        }
        return new XrFloatingWindowView(XQContext.INSTANCE.getContextSecurity(), params);
    }
}
