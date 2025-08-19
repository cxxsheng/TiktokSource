package X;

import Y.ACallableS418S0100000_31;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletPageUrl;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550020qKT extends AbstractC1558310qXq {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1558310qXq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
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
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1550020qKT(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "download_app_ad";
        this.b = IBridgeMethod.Access.PRIVATE;
    }

    public final void LIZIZ(AdDownloadModel adDownloadModel) throws JSONException {
        String downloadUrl;
        String packageName;
        BulletPageUrl bulletPageUrl = (BulletPageUrl) getContextProviderFactory().provideInstance(BulletPageUrl.class);
        if (bulletPageUrl != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_url", bulletPageUrl.getUrl());
            String name = null;
            if (adDownloadModel != null) {
                downloadUrl = adDownloadModel.getDownloadUrl();
            } else {
                downloadUrl = null;
            }
            jSONObject.put("url", downloadUrl);
            if (adDownloadModel != null) {
                packageName = adDownloadModel.getPackageName();
            } else {
                packageName = null;
            }
            jSONObject.put("package", packageName);
            if (adDownloadModel != null) {
                name = adDownloadModel.getName();
            }
            jSONObject.put(MiPushMessage.KEY_TITLE, name);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("rd_apk_download_intercept_log", jSONObject, "com.ss.android.ugc.aweme.bullet.bridge.jsdownload.DownloadAppAdMethod", "com.ss.android.ugc.aweme.bullet.bridge.jsdownload.DownloadAppAdMethod", "monitorAppDownload", "(Lcom/ss/android/downloadad/api/download/AdDownloadModel;)V", "0");
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        AdExtraParamsBundle adExtraParamsBundle;
        C1548490qI0 c1548490qI0;
        C1548480qHz c1548480qHz;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("is_landing_page_ad", 0) == 1) {
            IBulletContainer kitContainerApi = getKitContainerApi();
            StringParam stringParam = null;
            if (kitContainerApi != null) {
                adExtraParamsBundle = (AdExtraParamsBundle) kitContainerApi.extraSchemaModelOfType(AdExtraParamsBundle.class);
            } else {
                adExtraParamsBundle = null;
            }
            if (adExtraParamsBundle == null) {
                IBulletContainer kitContainerApi2 = getKitContainerApi();
                if (kitContainerApi2 != null && (c1548480qHz = (C1548480qHz) kitContainerApi2.extraSchemaModelOfType(C1548480qHz.class)) != null) {
                    C1550040qKV.LIZ("id", c1548480qHz.LJFF(), jSONObjectOptJSONObject);
                    C1550040qKV.LIZ("group_id", c1548480qHz.LJIIJJI(), jSONObjectOptJSONObject);
                    C1550040qKV.LIZ("log_extra", c1548480qHz.LJIIL().getValue(), jSONObjectOptJSONObject);
                    C1550040qKV.LIZ("name", c1548480qHz.LJIIIIZZ(), jSONObjectOptJSONObject);
                    C1550040qKV.LIZ("quick_app_url", c1548480qHz.LJIILL(), jSONObjectOptJSONObject);
                } else {
                    IBulletContainer kitContainerApi3 = getKitContainerApi();
                    if (kitContainerApi3 != null && (c1548490qI0 = (C1548490qI0) kitContainerApi3.extraSchemaModelOfType(C1548490qI0.class)) != null) {
                        C1550040qKV.LIZ("id", c1548490qI0.LIZJ(), jSONObjectOptJSONObject);
                        C1550040qKV.LIZ("group_id", c1548490qI0.LJIIIIZZ(), jSONObjectOptJSONObject);
                        C1550040qKV.LIZ("log_extra", c1548490qI0.LJIIIZ(), jSONObjectOptJSONObject);
                        C1550040qKV.LIZ("name", c1548490qI0.LJFF(), jSONObjectOptJSONObject);
                        C1550040qKV.LIZ("quick_app_url", c1548490qI0.LJIIJJI(), jSONObjectOptJSONObject);
                    }
                }
            } else {
                C1548530qI4.LIZ(getContextProviderFactory(), getKitContainerApi(), adExtraParamsBundle);
                Task.callInBackground(new ACallableS418S0100000_31(adExtraParamsBundle, 17));
                C1550040qKV.LIZ("id", adExtraParamsBundle.LIZIZ(), jSONObjectOptJSONObject);
                C1550040qKV.LIZ("group_id", adExtraParamsBundle.LJFF(), jSONObjectOptJSONObject);
                C1550040qKV.LIZ("log_extra", adExtraParamsBundle.LJI(), jSONObjectOptJSONObject);
                C1550040qKV.LIZ("name", adExtraParamsBundle.LJ(), jSONObjectOptJSONObject);
                StringParam stringParam2 = adExtraParamsBundle.LJIIIZ;
                if (stringParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("quickAppUrl");
                } else {
                    stringParam = stringParam2;
                }
                String value = stringParam.getValue();
                if (value == null) {
                    value = "";
                }
                C1550040qKV.LIZ("quick_app_url", value, jSONObjectOptJSONObject);
            }
        }
        IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) getContextProviderFactory().provideInstance(IJsAppDownloadManager.class);
        if (iJsAppDownloadManager != null) {
            try {
                LIZIZ(iJsAppDownloadManager.download(getContext(), params));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.jsd.dow48", "h", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            InterfaceC1550050qKW interfaceC1550050qKW = (InterfaceC1550050qKW) getContextProviderFactory().provideInstance(InterfaceC1550050qKW.class);
            if (interfaceC1550050qKW != null) {
                interfaceC1550050qKW.LIZ();
            }
            iReturn.onSuccess(new JSONObject());
            return;
        }
        iReturn.onFailed(-1, "jsdownload manager missing");
    }
}
