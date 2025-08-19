package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571190qsc extends AbstractC1506330pC0 {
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
    public C1571190qsc(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showLocationSelect";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1571210qse interfaceC1571210qseCreateSelectCityPopWindow = C19512111Fk.LIZIZ.createSelectCityPopWindow(AppMonitor.INSTANCE.getCurrentActivity());
        interfaceC1571210qseCreateSelectCityPopWindow.show();
        interfaceC1571210qseCreateSelectCityPopWindow.LIZ(new InterfaceC433380GsH() { // from class: X.0qsd
            @Override // X.InterfaceC433380GsH
            public final void LIZ(String str, boolean z) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventName", "locationSelected");
                    if (z) {
                        jSONObject.put("code", 1);
                        jSONObject.put("location", str);
                    } else {
                        jSONObject.put("code", 0);
                    }
                    this.LIZ.sendEvent("notification", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.SelectLocationMethod$handle$1", "onConfirm", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        iReturn.onRawSuccess(jSONObject);
    }
}
