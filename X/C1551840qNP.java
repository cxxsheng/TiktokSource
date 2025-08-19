package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551840qNP extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "CJPrefetch";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1551840qNP(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("merchant_id");
        String strOptString2 = params.optString("uid");
        String strOptString3 = params.optString(Constants.APP_ID);
        String strOptString4 = params.optString("exts");
        if (getContext() == null) {
            CrashlyticsWrapper.log("getContext is null!");
            Logger.throwException(new Throwable("getContext is null!"));
        }
        Context context = getContext();
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(context);
        companion.preLoadCheckoutCounterDataForH5(strOptString3, strOptString, strOptString2, null, strOptString4);
    }
}
