package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;

/* renamed from: X.14rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20437114rG implements InterfaceC557060LmH {
    public static final C20437114rG LIZIZ = new C20437114rG();

    public final Message.Builder LIZ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getBeanCreateService().createMessageBuilder();
    }

    public final TraceLog LIZIZ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getBeanCreateService().createTraceLog();
    }
}
