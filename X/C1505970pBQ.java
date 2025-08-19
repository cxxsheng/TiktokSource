package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505970pBQ implements JSEventDelegate {
    public final /* synthetic */ CallContext LIZ;

    public C1505970pBQ(CallContext callContext) {
        this.LIZ = callContext;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.sendJsEvent(eventName, map);
    }
}
