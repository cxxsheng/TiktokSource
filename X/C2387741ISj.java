package X;

import com.bytedance.ruler.baseecom.interfaces.IExprContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1ISj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387741ISj implements IExprContext {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    @Override // com.bytedance.ruler.baseecom.interfaces.IExprContext
    public final Object getService(Object serviceKey) {
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        return null;
    }

    @Override // com.bytedance.ruler.baseecom.interfaces.IExprContext
    public final void registerService(Object serviceKey, Object service) {
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        Intrinsics.checkNotNullParameter(service, "service");
    }

    public C2387741ISj(String eventToken, String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventToken, "eventToken");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventToken;
        this.LIZIZ = eventName;
        this.LIZJ = params;
    }
}
