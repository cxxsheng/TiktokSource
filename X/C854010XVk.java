package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854010XVk {
    public final C854020XVl LIZ = new JsEventSubscriber() { // from class: X.0XVl
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            jsEvent.getEventName();
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                FormatExtensionKtKt.toJSONString(params);
            }
            try {
                if (Intrinsics.areEqual(jsEvent.getEventName(), "csp_im_transfer_manual")) {
                    C664002bj.LIZIZ("csp_im_transfer_manual");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.helpdesk.HelpDeskFeedbackComponent$alogEventSubscriber$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };
}
