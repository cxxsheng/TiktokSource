package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280400jJb extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1280400jJb(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "monitorLog";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (params.length() == 0) {
            iReturn.onFailed(0, "params is empty");
            return;
        }
        String strOptString = params.optString("log_type");
        if (TextUtils.isEmpty(strOptString)) {
            iReturn.onFailed(0, "log_type is empty");
            return;
        }
        String strOptString2 = params.optString("service");
        if (TextUtils.equals(strOptString, "service_monitor") && TextUtils.isEmpty(strOptString2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("service is required while log_type=");
            sb.append(strOptString);
            iReturn.onFailed(0, StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Object objOpt = params.opt("status");
            if (objOpt != null) {
                jSONObject.put("status", objOpt);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.MonitorLogMethod", "transformJsonField", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            Object objOpt2 = params.opt("value");
            if (objOpt2 != null) {
                jSONObject.put("value", objOpt2);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.fra1.MonitorLogMethod", "transformJsonField", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C1271630j5S.monitorCommonLog(strOptString, strOptString2, jSONObject);
        iReturn.onSuccess(null);
    }
}
