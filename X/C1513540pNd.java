package X;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0pNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513540pNd extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1513540pNd(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "adjustPopupHeight";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
        int iOptInt = jSONObject.optInt("heightPercent", 100);
        boolean zOptBoolean = jSONObject.optBoolean("animated", true);
        boolean zOptBoolean2 = jSONObject.optBoolean("draggable", false);
        try {
            IPopUpService iPopUpService = (IPopUpService) ServiceCenter.Companion.instance().get("Rifle", IPopUpService.class);
            if (iPopUpService != null) {
                if (iPopUpService.adjustHeight(iOptInt, zOptBoolean, zOptBoolean2)) {
                    iReturn.onSuccess(null, 0, "report success");
                    return;
                } else {
                    iReturn.onFailed(-1, "No popup exists");
                    return;
                }
            }
            iReturn.onFailed(-1, "Unknown error");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.br.rif7", "h", "java/lang/Throwable", ProfileManager.VERSION);
            iReturn.onFailed(-1, O.C("Unknown error:", th.getMessage()));
        }
    }
}
