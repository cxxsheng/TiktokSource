package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19859112gE extends AbstractC1506330pC0 {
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
    public C19859112gE(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "pay";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        C19859312gG.LIZ().LIZIZ(new WeakReference<>(context), new C19858712gA(new BaseCommonJavaMethod.IReturn() { // from class: X.0hhc
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
            public final void onRawSuccess(JSONObject jSONObject) {
                iReturn.onRawSuccess(jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
            public final void onSuccess(Object obj) {
                iReturn.onSuccess(obj);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
            public final void onFailed(int i, String str) {
                iReturn.onFailed(i, str);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
            public final void onSuccess(Object obj, int i, String str) {
                iReturn.onSuccess(obj, i, str);
            }
        })).LIZIZ(params);
    }
}
