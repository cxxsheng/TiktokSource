package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1693800u4N implements JsEventSubscriber {
    public final InterfaceC1694010u4i a;

    public C1693980u4f LIZ(XReadableMap xReadableMap) {
        return new C1693980u4f();
    }

    public C1693800u4N(InterfaceC1694010u4i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        ALog.i("BaseLoginRefreshJsEventSubscriber", "onReceiveJsEvent");
        this.a.D21(LIZ(jsEvent.getParams()));
    }
}
