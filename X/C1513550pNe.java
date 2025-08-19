package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import org.json.JSONObject;

/* renamed from: X.0pNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513550pNe extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "updateNavBar";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1513550pNe(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
        String strOptString = jSONObject.optString("topbar_type", "");
        RifleEventCenter.LIZLLL.getClass();
        C1515000pPz.LIZ().LIZ(EventType.UPDATE_NAV_BAR, new C1513560pNf(strOptString));
        iReturn.onSuccess(null);
    }
}
