package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.apm.ApmContext;
import com.bytedance.services.apm.api.IFileUploadCallback;
import java.io.File;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445580HSn implements InterfaceC445590HSo {
    @Override // X.InterfaceC445590HSo
    public final void LIZ(File file, IFileUploadCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            callback.onFail("hostContext is null");
            return;
        }
        String serverDeviceId = iHostContext.getServerDeviceId();
        if (serverDeviceId != null && serverDeviceId.length() != 0) {
            int iAppId = iHostContext.appId();
            JSONObject jSONObject = new JSONObject();
            Map<String, String> queryParamsMap = ApmContext.getQueryParamsMap();
            if (queryParamsMap != null) {
                for (Map.Entry<String, String> entry : queryParamsMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            new C445530HSi().uploadFiles(String.valueOf(iAppId), serverDeviceId, "live_hprof_dump", CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath()), "dump.hprof", jSONObject, callback);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        callback.onFail("did is null");
    }
}
