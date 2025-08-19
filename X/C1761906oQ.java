package X;

import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1761906oQ extends AbstractC1761806oP<JsonObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RxBus.LIZJ().LIZ(new LiveEvent(7));
        finishWithSuccess();
    }
}
