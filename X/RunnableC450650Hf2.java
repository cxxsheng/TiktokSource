package X;

import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC450650Hf2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC450650Hf2(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, String> uiAdaptationParams = C452680HiJ.LIZ(C0HAY.LIZ);
        Intrinsics.checkExpressionValueIsNotNull(uiAdaptationParams, "uiAdaptationParams");
        for (Map.Entry entry : ((HashMap) uiAdaptationParams).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        PermissionBootEventServiceImpl.LIZ.getClass();
        for (Map.Entry entry2 : ((LinkedHashMap) PermissionBootEventServiceImpl.LIZIZ()).entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        jSONObject.put("msg", this.a);
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getMultiProcessEventSenderService().onEventV3("dismiss_gif_permission_page", jSONObject);
    }
}
