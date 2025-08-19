package X;

import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111850evk implements JsEventSubscriber {
    public InterfaceC1111870evm a;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (this.a != null) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0evl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1111870evm interfaceC1111870evm = this.a.a;
                    if (interfaceC1111870evm != null) {
                        interfaceC1111870evm.onReceivePreloadEvent(jsEvent.getEventName());
                    }
                }
            });
        }
    }
}
