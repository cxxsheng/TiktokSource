package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;

/* renamed from: X.0PSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649420PSn {
    public static float LIZ() {
        HostLargeFontParam hostLargeFontModeParams;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (hostLargeFontModeParams = iMiddleWareHostContext.getHostLargeFontModeParams()) != null) {
            return hostLargeFontModeParams.getFontScale();
        }
        return 1.0f;
    }

    public static float LIZIZ() {
        HostLargeFontParam hostLargeFontModeParams;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (hostLargeFontModeParams = iMiddleWareHostContext.getHostLargeFontModeParams()) != null) {
            return hostLargeFontModeParams.getViewZoom();
        }
        return 1.0f;
    }

    public static boolean LIZJ() {
        HostLargeFontParam hostLargeFontModeParams;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (hostLargeFontModeParams = iMiddleWareHostContext.getHostLargeFontModeParams()) != null) {
            return hostLargeFontModeParams.isLargeFontMode();
        }
        return false;
    }

    public static boolean LIZLLL() {
        HostLargeFontParam hostLargeFontModeParams;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext == null || (hostLargeFontModeParams = iMiddleWareHostContext.getHostLargeFontModeParams()) == null || !hostLargeFontModeParams.isViewZoomEnable() || !LIZJ()) {
            return false;
        }
        return true;
    }
}
