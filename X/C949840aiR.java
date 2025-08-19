package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949840aiR {
    public static final void LIZ(Object subscriber, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        try {
            EventCenter.unregisterJsEventSubscriber(eventName, (JsEventSubscriber) subscriber);
            new C949850aiS("Success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.UnsubscribeEventImplKt", "unsubscribeEventImpl", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "Fail";
            }
            new C949850aiS(message);
        }
    }
}
