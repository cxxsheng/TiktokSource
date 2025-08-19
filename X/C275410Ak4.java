package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ak4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275410Ak4 {
    @JvmStatic
    public static void LIZ(int i) {
        IMiddlewareHostAction iMiddlewareHostAction;
        if (C18CQ.LIZ && (iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
            iMiddlewareHostAction.requestBlockGc(i);
        }
    }

    @JvmStatic
    public static void LIZIZ(boolean z) {
        IMiddlewareHostAction iMiddlewareHostAction;
        if (C18CQ.LIZ && (iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)) != null) {
            iMiddlewareHostAction.requestBlockJitGc(z);
        }
    }
}
