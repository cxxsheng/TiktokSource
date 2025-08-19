package X;

import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C94, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C94 implements BdpBusinessMethodService {
    public final HashMap<String, IHostBusinessMethodExecutor> a = new HashMap<>();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService
    public final void unregisterBusinessMethod(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a.remove(eventName);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService
    public final void registerBusinessMethod(String eventName, IHostBusinessMethodExecutor executor) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.a.put(eventName, executor);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService
    public final IHostBusinessMethodExecutor.BusinessMethodResult syncExecuteBusinessMethod(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHostBusinessMethodExecutor iHostBusinessMethodExecutor = this.a.get(eventName);
        if (iHostBusinessMethodExecutor != null) {
            return iHostBusinessMethodExecutor.executeSync(jSONObject);
        }
        IHostBusinessMethodExecutor iHostBusinessMethodExecutor2 = this.a.get(eventName);
        if (iHostBusinessMethodExecutor2 != null) {
            return iHostBusinessMethodExecutor2.executeSync(jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService
    public final void asyncExecuteBusinessMethod(String eventName, JSONObject jSONObject, IHostBusinessMethodExecutor.IHostBusinessMethodCallback iHostBusinessMethodCallback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHostBusinessMethodExecutor iHostBusinessMethodExecutor = this.a.get(eventName);
        if (iHostBusinessMethodExecutor != null) {
            iHostBusinessMethodExecutor.executeAsync(jSONObject, iHostBusinessMethodCallback);
        } else {
            if (iHostBusinessMethodCallback == null) {
                return;
            }
            iHostBusinessMethodCallback.onResponse(IHostBusinessMethodExecutor.BusinessMethodResult.Companion.createNotFoundResult(null));
        }
    }
}
