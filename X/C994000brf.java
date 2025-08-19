package X;

import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994000brf extends AbstractC993990bre {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C994000brf(JsEventSubscriber subscriber) {
        super(subscriber);
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        this.a.onReceiveJsEvent(jsEvent);
    }
}
