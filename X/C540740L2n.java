package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0L2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540740L2n extends AbstractC1506330pC0 {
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
    public C540740L2n(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "scan";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        JSONObject jSONObject;
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "h5");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.bridge.common.OpenScanMethod", "com.ss.android.ugc.aweme.bullet.bridge.common.OpenScanMethod", "handle", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/bullet/bridge/BaseBridgeMethod$IReturn;)V", "0");
        if (params.has("args")) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(params, "args");
            if (jSONObject != null && jSONObject.has("feature") && TextUtils.equals("company_coupon", jSONObject.optString("feature"))) {
                i = 3;
            }
            QrCodeImpl.LJIIJJI().openQRCodeScanActivity(getContext(), false, i);
            if (jSONObject != null && jSONObject.has("should_close_self") && JSONObjectProtectorUtils.getBoolean(jSONObject, "should_close_self") && (getContext() instanceof Activity)) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).finish();
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            iReturn.onRawSuccess(jSONObject2);
        }
        jSONObject = null;
        i = -1;
        QrCodeImpl.LJIIJJI().openQRCodeScanActivity(getContext(), false, i);
        if (jSONObject != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context2).finish();
        }
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put("code", 1);
        iReturn.onRawSuccess(jSONObject22);
    }
}
