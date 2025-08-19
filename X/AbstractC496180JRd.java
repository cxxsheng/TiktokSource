package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppConstant$ActionWhenNotInstall;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0JRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC496180JRd extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        LaunchAppConstant$ActionWhenNotInstall launchAppConstant$ActionWhenNotInstall;
        C496280JRn c496280JRn = new C496280JRn(apiInvokeInfo);
        final C496190JRe c496190JRe = (C496190JRe) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) c496190JRe.LIZ.getService(LaunchExternalAppService.class);
        C496150JRa launchAppConfig = launchExternalAppService.getLaunchAppConfig();
        if (launchAppConfig != null && !TextUtils.isEmpty(launchAppConfig.LIZIZ) && !TextUtils.isEmpty(launchAppConfig.LIZ)) {
            if (!launchExternalAppService.hasPermission()) {
                c496190JRe.reportLaunchAppEvent("have no permission");
                c496190JRe.callbackData(ApiCallbackData.Builder.createFail(c496190JRe.getApiName(), "have no permission", 21100, 1, "D").build());
                return;
            }
            if (!launchExternalAppService.isSceneValid()) {
                c496190JRe.reportLaunchAppEvent("invalid scene");
                c496190JRe.callbackData(ApiCallbackData.Builder.createFail(c496190JRe.getApiName(), "invalid scene", 21102, 3, "D").build());
                return;
            }
            c496190JRe.reportLaunchAppEvent(null);
            String str = launchAppConfig.LIZIZ;
            String str2 = c496280JRn.LIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String strGenerateLaunchScheme = launchExternalAppService.generateLaunchScheme(str2);
            Boolean bool = c496280JRn.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.getApp");
            if (bool.booleanValue() && launchExternalAppService.canDownloadWhenAppNotInstall()) {
                launchAppConstant$ActionWhenNotInstall = LaunchAppConstant$ActionWhenNotInstall.DOWNLOAD;
            } else {
                launchAppConstant$ActionWhenNotInstall = LaunchAppConstant$ActionWhenNotInstall.DO_NOTHING;
            }
            String str4 = launchAppConfig.LIZJ;
            if (str4 != null) {
                str3 = str4;
            }
            launchExternalAppService.launchExternalApp(new C1809170x4S(str, launchAppConfig.LIZ, strGenerateLaunchScheme, launchAppConstant$ActionWhenNotInstall, str3, true, null, null, 192), new ExtendOperateListenerWrapper<LaunchAppError>() { // from class: X.0JRf
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                    this.LIZ.callbackOk();
                }

                {
                    super(this.LIZ);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum r7, ExtendOperateResult operateResult) {
                    LaunchAppError failType = (LaunchAppError) r7;
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    int i = C496210JRg.LIZ[failType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            C496190JRe c496190JRe2 = this.LIZ;
                            c496190JRe2.callbackData(ApiCallbackData.Builder.createFail(c496190JRe2.getApiName(), "launch error", 21103, 5, "D").build());
                            return;
                        } else {
                            C496190JRe c496190JRe3 = this.LIZ;
                            c496190JRe3.callbackData(ApiCallbackData.Builder.createFail(c496190JRe3.getApiName(), "need update", 21300, 4, "D").build());
                            return;
                        }
                    }
                    this.LIZ.callbackOk();
                }
            });
            return;
        }
        c496190JRe.reportLaunchAppEvent("app json config error");
        c496190JRe.callbackData(ApiCallbackData.Builder.createFail(c496190JRe.getApiName(), "app json config error", 21101, 2, "D").build());
    }

    public AbstractC496180JRd(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
