package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509580pHF extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1509580pHF(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "setSlideBack";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
        Object context = getContext();
        String strOptString = jSONObject.optString("forbid_slide_back");
        if (context instanceof InterfaceC1509600pHH) {
            ((InterfaceC1509600pHH) context).bJ(Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
            iReturn.onSuccess(new JSONObject());
        } else {
            iReturn.onFailed(0, "");
        }
    }
}
