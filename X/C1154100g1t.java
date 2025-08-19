package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154100g1t extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getLightPageData";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1154100g1t(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String qponLightRawData;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        AwemeRawAd awemeRawAd = (AwemeRawAd) getContextProviderFactory().provideInstance(AwemeRawAd.class);
        String qponLightRawData2 = null;
        if (awemeRawAd != null) {
            qponLightRawData = awemeRawAd.getQponLightRawData();
        } else {
            qponLightRawData = null;
        }
        if (qponLightRawData != null && qponLightRawData.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            iReturn.onRawSuccess(new JSONObject().put("code", 0));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        if (awemeRawAd != null) {
            qponLightRawData2 = awemeRawAd.getQponLightRawData();
        }
        jSONObject.put("data", qponLightRawData2);
        iReturn.onRawSuccess(jSONObject);
    }
}
