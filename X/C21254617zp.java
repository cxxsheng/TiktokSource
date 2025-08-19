package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21254617zp implements InterfaceC1131130fQq {
    public final CallContext LIZ;

    public C21254617zp(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.LIZ = callContext;
    }

    @Override // X.InterfaceC1131130fQq
    public final void sendEvent(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.sendJsEvent(event, params);
    }
}
