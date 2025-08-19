package X;

import com.bytedance.ies.web.jsbridge2.CallbackHook;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;

/* renamed from: X.0pXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519550pXK implements IMethodInvocationListener {
    public CallbackHook LIZ;

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, String str2) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
        onInvoked(str, str2);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(String str, String str2, int i, String str3) {
        onRejected(str, str2, i);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
        onRejected(str, str2, i, str3);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
        CallbackHook callbackHook = this.LIZ;
        if (callbackHook != null) {
            callbackHook.onBridgeReject(js2JavaCall, i);
        }
    }
}
