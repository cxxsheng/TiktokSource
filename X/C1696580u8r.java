package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1696580u8r implements JsEventSubscriber {
    public final InterfaceC1696700u93 a;

    public C1696450u8e LIZ(XReadableMap xReadableMap) {
        return new C1696450u8e();
    }

    public C1696580u8r(InterfaceC1696700u93 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        ALog.i("BasePayJsEventSubscriber", "onReceiveJsEvent");
        this.a.ky(LIZ(jsEvent.getParams()));
    }
}
