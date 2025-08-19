package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512560pM3 extends AbstractC1506610pCS {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "adInfo";
    }

    @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1512560pM3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506610pCS
    public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
        C1548490qI0 c1548490qI0;
        long jLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
        IBulletContainer iBulletContainer = getIBulletContainer();
        StringParam stringParam = null;
        if (iBulletContainer != null && (c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class)) != null) {
            Long value = c1548490qI0.LIZLLL().getValue();
            int i = 1;
            if (value != null && value.longValue() > 0) {
                jLIZ = value.longValue();
            } else {
                jLIZ = c1548490qI0.LIZ();
            }
            jSONObject.put("cid", jLIZ);
            jSONObject.put("ad_id", c1548490qI0.LIZ());
            IntegerParam integerParam = c1548490qI0.LJIIJ;
            if (integerParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSystemOrigin");
                integerParam = null;
            }
            jSONObject.put("ad_type", integerParam.getValue());
            jSONObject.put("log_extra", c1548490qI0.LJIIIZ());
            jSONObject.put("download_url", c1548490qI0.LJII());
            jSONObject.put(Constants.PACKAGE_NAME, c1548490qI0.LJI());
            jSONObject.put("app_name", c1548490qI0.LJFF());
            StringParam stringParam2 = c1548490qI0.LJJIZ;
            if (stringParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("complianceData");
                stringParam2 = null;
            }
            jSONObject.put("compliance_data", stringParam2.getValue());
            Long value2 = c1548490qI0.LIZIZ().getValue();
            if (value2 != null && value2.longValue() == 0) {
                i = 0;
            }
            jSONObject.put("code", i);
            String strLJIIIIZZ = c1548490qI0.LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                jSONObject.put("group_id", strLJIIIIZZ);
            }
            try {
                StringParam stringParam3 = c1548490qI0.LJJIJIL;
                if (stringParam3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackUrlList");
                } else {
                    stringParam = stringParam3;
                }
                String value3 = stringParam.getValue();
                if (value3 == null) {
                    value3 = "";
                }
                jSONObject.put("track_url_list", new JSONArray(value3));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.bri.br.met1.AdInfoMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
            }
            InterfaceC1512570pM4 interfaceC1512570pM4 = (InterfaceC1512570pM4) getContextProviderFactory().provideInstance(InterfaceC1512570pM4.class);
            if (interfaceC1512570pM4 != null) {
                IBulletActivityWrapper activityWrapper = getActivityWrapper();
                if (activityWrapper != null) {
                    activityWrapper.getActivity();
                }
                interfaceC1512570pM4.LIZ(jSONObject);
            }
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
