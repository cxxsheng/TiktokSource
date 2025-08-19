package X;

import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623960sFj {
    @JvmStatic
    public static final InterfaceC1623900sFd LIZ() {
        IMiddlewareMsgWindowService iMiddlewareMsgWindowService = (IMiddlewareMsgWindowService) ServiceManager.getService(IMiddlewareMsgWindowService.class);
        if (iMiddlewareMsgWindowService != null) {
            return iMiddlewareMsgWindowService.cardMonitor();
        }
        return null;
    }

    @JvmStatic
    public static final C07YY LIZIZ(String nodeName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        return new C07YY(nodeName);
    }
}
