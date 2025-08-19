package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginError;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginPlatformResult;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0JCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492480JCx extends AbstractC492490JCy {
    public long LIZIZ;

    public final void monitorGetSessionFail(BdpUserInfo bdpUserInfo) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login host success, but get userInfo: ");
        sb.append(bdpUserInfo);
        BdpLogger.e("LoginApiHandler", StringBuilderCache.release(sb));
        BdpAppContext bdpAppContext = this.LIZ;
        if (bdpUserInfo.isLogin) {
            i = 1002;
        } else {
            i = 1001;
        }
        AppBrandMonitor.statusRate(bdpAppContext, null, null, "mp_user_session_id_error", i, new JSONObject());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C492480JCx(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void LIZ(final boolean z, final BdpUserInfo bdpUserInfo) {
        String str;
        PlatformService platformService = (PlatformService) this.LIZ.getService(PlatformService.class);
        if (bdpUserInfo != null) {
            str = bdpUserInfo.sessionId;
        } else {
            str = null;
        }
        platformService.loginPlatform(z, str, this.LIZIZ, new ExtendDataFetchListenerWrapper<LoginPlatformResult, LoginError>() { // from class: X.0JCw
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<LoginPlatformResult, LoginError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (!operateResult.isPlatformServerError() && !operateResult.isRequestFailError()) {
                    super.onCommonError(operateResult);
                    return;
                }
                C492480JCx c492480JCx = this.LIZIZ;
                c492480JCx.callbackData(ApiCallbackData.Builder.createFail(c492480JCx.getApiName(), String.format("service error:%s,errCode=%s", operateResult.getErrMsg(), String.valueOf(operateResult.getNetErrorCode())), 21101, 2, "F").build());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(Object obj) {
                LoginPlatformResult data = (LoginPlatformResult) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = data.data;
                if (jSONObject != null && !jSONObject.optBoolean("isLogin") && z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get login user info:");
                    sb.append(bdpUserInfo);
                    sb.append(", but server return not login");
                    BdpLogger.e("LoginApiHandler", StringBuilderCache.release(sb));
                    AppBrandMonitor.statusRate(this.LIZIZ.LIZ, null, null, "mp_user_session_id_error", 1005, new JSONObject());
                    C492480JCx c492480JCx = this.LIZIZ;
                    ((HostService) c492480JCx.LIZ.getService(HostService.class)).loginHostApp(new C492500JCz(c492480JCx, false));
                    Event.Builder builder = Event.builder("mp_login", this.LIZIZ.LIZ, null, null);
                    builder.kv("force", Boolean.valueOf(z));
                    builder.flush();
                    return;
                }
                this.LIZIZ.callbackOk(new SandboxJsonObject(data.data));
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                C492480JCx c492480JCx = this.LIZIZ;
                String errMsg = operateResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "network error";
                }
                c492480JCx.callbackData(ApiCallbackData.Builder.createFail(c492480JCx.getApiName(), String.format("service error:%s", errMsg), 21101, 2, "U").build());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZIZ);
            }
        });
    }

    public final boolean requestLoginMiniAppPlatform(boolean z, BdpUserInfo bdpUserInfo) {
        String str;
        String str2;
        String str3;
        if (bdpUserInfo == null) {
            AccountHelper accountHelper = AccountHelper.INSTANCE;
            String appId = this.LIZ.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            BdpUserInfo userInfo = accountHelper.getUserInfo(appId);
            if (userInfo.isLogin && ((str3 = userInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str3))) {
                monitorGetSessionFail(userInfo);
            }
            if (z && !userInfo.isLogin && ((str2 = userInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str2))) {
                return false;
            }
            LIZ(z, userInfo);
            return true;
        }
        LIZ(z, bdpUserInfo);
        if (!bdpUserInfo.isLogin || (str = bdpUserInfo.sessionId) == null || StringsKt__StringsKt.isBlank(str)) {
            monitorGetSessionFail(bdpUserInfo);
        }
        return true;
    }
}
