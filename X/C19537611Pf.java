package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19537611Pf extends AbstractC19537111Pa {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "gsdk.orderApp";
    }

    @Override // X.AbstractC19537111Pa, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19537611Pf(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC19537111Pa
    public final void LIZIZ(Context context, JSONObject data, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C11OZ c11oz = this.a;
        if (c11oz != null && c11oz.LJFF(context, data)) {
            iReturn.onSuccess(null);
        } else {
            iReturn.onFailed(-1, "orderApp failed");
        }
    }
}
