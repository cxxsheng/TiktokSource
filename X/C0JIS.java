package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.CheckSessionError;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.handler.ui.im.JoinGroupType;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinFansGroupCallback;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JIS, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JIS extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackServiceError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("service error , code = %s", str), 21100, 1, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws InterruptedException {
        final C0JIU c0jiu = new C0JIU(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c0jiu.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C0JIV c0jiv = (C0JIV) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (Intrinsics.areEqual(JoinGroupType.FANS.getType(), c0jiu.LIZIZ)) {
            String strRequestOpenId = ((UserInfoManager) c0jiv.LIZ.getService(UserInfoManager.class)).requestOpenId();
            String str = "";
            if (!TextUtils.isEmpty(strRequestOpenId)) {
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                if (bdpAwemeService != null) {
                    Boolean bool = Boolean.TRUE;
                    String appId = c0jiv.LIZ.getAppInfo().getAppId();
                    if (appId == null) {
                        appId = "";
                    }
                    Intrinsics.checkNotNull(strRequestOpenId);
                    String str2 = c0jiu.LIZJ;
                    Boolean bool2 = c0jiu.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.isHalfPage");
                    bdpAwemeService.joinFansGroup(bool, appId, strRequestOpenId, str2, bool2.booleanValue(), c0jiu.LJ, new JoinFansGroupCallback() { // from class: X.0JIT
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinFansGroupCallback
                        public final void onComplete(Integer num, String str3, String schema) {
                            String strValueOf;
                            if (num != null) {
                                if (num.intValue() == 0) {
                                    if (!TextUtils.isEmpty(schema)) {
                                        C0JIV c0jiv2 = c0jiv;
                                        Boolean bool3 = c0jiu.LIZLLL;
                                        Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.isHalfPage");
                                        boolean zBooleanValue = bool3.booleanValue();
                                        Intrinsics.checkNotNull(schema);
                                        c0jiv2.getClass();
                                        Intrinsics.checkNotNullParameter(schema, "schema");
                                        Activity currentActivity = c0jiv2.LIZ.getCurrentActivity();
                                        if (currentActivity != null) {
                                            BdpAuthPrivateMsgService bdpAuthPrivateMsgService = (BdpAuthPrivateMsgService) BdpManager.getInst().getService(BdpAuthPrivateMsgService.class);
                                            if (bdpAuthPrivateMsgService == null) {
                                                c0jiv2.callbackFeatureNotSupport();
                                            } else {
                                                bdpAuthPrivateMsgService.joinGroup(currentActivity, c0jiv2.LIZ.getAppInfo().getAppId(), zBooleanValue, schema);
                                                c0jiv2.callbackOk();
                                            }
                                            if (Unit.INSTANCE != null) {
                                                return;
                                            }
                                        }
                                        c0jiv2.callbackInternalError("currentActivity is null");
                                        return;
                                    }
                                    callbackServiceError("-3");
                                    return;
                                }
                                if (num.intValue() == -1) {
                                    C0JIV c0jiv3 = c0jiv;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    c0jiv3.callbackInternalError(str3);
                                    return;
                                }
                                if (num != null) {
                                    if (num.intValue() != 2150003 && num.intValue() != 2100005) {
                                        if (num.intValue() == 2190006) {
                                            C0JIV c0jiv4 = c0jiv;
                                            c0jiv4.callbackData(ApiCallbackData.Builder.createFail(c0jiv4.getApiName(), "have no permission", 21102, 2, "D").build());
                                            return;
                                        }
                                    } else {
                                        C0JIV c0jiv5 = c0jiv;
                                        c0jiv5.callbackData(ApiCallbackData.Builder.createFail(c0jiv5.getApiName(), String.format("Internal error , code = %s", String.valueOf(num)), 21101, 91, "F").build());
                                        return;
                                    }
                                }
                            }
                            C0JIV c0jiv6 = c0jiv;
                            if (num != null) {
                                strValueOf = String.valueOf(num);
                            } else {
                                strValueOf = "-2";
                            }
                            c0jiv6.callbackServiceError(strValueOf);
                        }
                    });
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                c0jiv.callbackInternalError("awemeService is null");
                return;
            }
            PlatformService platformService = (PlatformService) c0jiv.LIZ.getService(PlatformService.class);
            BdpAppContext bdpAppContext = c0jiv.LIZ;
            String appId2 = bdpAppContext.getAppInfo().getAppId();
            if (appId2 != null) {
                str = appId2;
            }
            platformService.checkSession(bdpAppContext, str, new ExtendOperateListenerWrapper<CheckSessionError>() { // from class: X.0JIR
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                    C0JIV c0jiv2 = this.LIZ;
                    c0jiv2.callbackData(ApiCallbackData.Builder.createFail(c0jiv2.getApiName(), "get openid fail", 21104, 4, "F").build());
                }

                {
                    super(this.LIZ);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    callbackHostNotLoginError();
                }
            });
            return;
        }
        c0jiv.callbackData(AbsApiHandler.Companion.buildParamInvalid(c0jiv.getApiName(), "type"));
    }

    public C0JIS(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
