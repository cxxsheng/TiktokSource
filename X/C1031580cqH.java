package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031580cqH extends AbstractC1506330pC0 {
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
    public C1031580cqH(ContextProviderFactory factory) {
        super(factory);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = "minigameClick";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String string = params.get("schema").toString();
        if (!TextUtils.isEmpty(string)) {
            C20741315zE.LIZIZ(string);
            iReturn.onSuccess("success");
        } else {
            iReturn.onFailed(-1, "schema is null");
        }
    }
}
