package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514030pOQ extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "reportAd";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514030pOQ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final Activity LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZIZ(((ContextWrapper) context).getBaseContext());
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        C1544560qBf c1544560qBf;
        String strLIZJ;
        AdExtraParamsBundle adExtraParamsBundle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (adExtraParamsBundle = (AdExtraParamsBundle) kitContainerApi.extraSchemaModelOfType(AdExtraParamsBundle.class)) != null) {
            strLIZJ = adExtraParamsBundle.LIZJ();
        } else {
            IBulletContainer kitContainerApi2 = getKitContainerApi();
            if (kitContainerApi2 == null || (c1544560qBf = (C1544560qBf) kitContainerApi2.extraSchemaModelOfType(C1544560qBf.class)) == null) {
                return;
            } else {
                strLIZJ = c1544560qBf.LIZJ();
            }
        }
        if (strLIZJ != null) {
            C1033090csi.LIZ.LIZ().LJIILLIIL(LIZIZ(getContext()), strLIZJ, "");
        }
    }
}
