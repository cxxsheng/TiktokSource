package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;

/* renamed from: X.0q7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542000q7X extends BaseBridgeMethod {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        this.b = access;
    }

    public C1542000q7X(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "appInfo";
        this.b = IBridgeMethod.Access.PUBLIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r8, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1542000q7X.handle(org.json.JSONObject, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod$IReturn):void");
    }
}
