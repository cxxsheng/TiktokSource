package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531610KmK extends AbstractC1506330pC0 {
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
    public C531610KmK(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "setTitle";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        AbstractC1549270qJG abstractC1549270qJG;
        BulletCommonTitleBar bulletCommonTitleBar;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        String strOptString = params.optString(MiPushMessage.KEY_TITLE);
        if (strOptString != null && strOptString.length() != 0) {
            Object objProvideInstance = getContextProviderFactory().provideInstance(IBulletRootContainer.class);
            if ((objProvideInstance instanceof AbstractC1549270qJG) && (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) != null && (bulletCommonTitleBar = abstractC1549270qJG.d) != null) {
                bulletCommonTitleBar.setTitle(strOptString);
            }
        }
    }
}
