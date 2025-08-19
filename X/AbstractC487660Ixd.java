package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.auth.AuthContextService;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.permission.contextservice.manager.PhoneNumberOptimizeAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Ixd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC487660Ixd extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        final C487690Ixg c487690Ixg = new C487690Ixg(apiInvokeInfo);
        final C485230Iti c485230Iti = (C485230Iti) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((AuthContextService) c485230Iti.LIZ.getService(AuthContextService.class)).authPreCheck("getPhoneNumber", false, true, new C0JIZ() { // from class: X.0Ixe
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0IxM] */
            @Override // X.C0JIZ
            public final void LIZ(C487680Ixf result) {
                String string;
                Intrinsics.checkNotNullParameter(result, "result");
                int i = result.LIZ;
                if (i != 0) {
                    String str = "";
                    if (i != 3) {
                        C485230Iti c485230Iti2 = c485230Iti;
                        c485230Iti2.callbackData(ApiCallbackData.Builder.createFail(c485230Iti2.getApiName(), "", 21102, 2, "F").build());
                        return;
                    }
                    C485230Iti c485230Iti3 = c485230Iti;
                    Long l = result.LIZIZ;
                    if (l != null) {
                        string = l.toString();
                    } else {
                        string = null;
                    }
                    String str2 = result.LIZJ;
                    if (str2 != null) {
                        str = str2;
                    }
                    c485230Iti3.callbackData(ApiCallbackData.Builder.createFail(c485230Iti3.getApiName(), String.format("errNo=%s, errMsg=%s", string, str), 21101, 1, "U").build());
                    return;
                }
                C485230Iti c485230Iti4 = c485230Iti;
                C487690Ixg c487690Ixg2 = c487690Ixg;
                c485230Iti4.getClass();
                ((PhoneNumberService) c485230Iti4.LIZ.getService(PhoneNumberService.class)).getPhoneNumberManager().LIZJ(c487690Ixg2.LIZ, c487690Ixg2.LIZIZ, new ExtendDataFetchListenerWrapper<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType>() { // from class: X.0IxM
                    {
                        super(this.LIZIZ);
                    }

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onCommonError(ExtendDataFetchResult<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> operateResult) {
                        boolean zAreEqual;
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        C485230Iti c485230Iti5 = this.LIZIZ;
                        boolean enablePhoneNumberAuthOpt = PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt();
                        StringBuilder sb = new StringBuilder();
                        sb.append(operateResult.getResultType().getDesc());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(": ");
                        sb2.append(operateResult.getErrMsg());
                        String strRelease = StringBuilderCache.release(sb2);
                        String errMsg = operateResult.getErrMsg();
                        if (errMsg == null || StringsKt__StringsKt.isBlank(errMsg) || strRelease == null) {
                            strRelease = "";
                        }
                        sb.append(strRelease);
                        String string2 = sb.toString();
                        C487480IxL data = operateResult.getData();
                        if (data != null) {
                            zAreEqual = Intrinsics.areEqual(data.LJI, Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        C485230Iti.LIZ(c485230Iti5, "fail", enablePhoneNumberAuthOpt, false, string2, zAreEqual, 4);
                        super.onCommonError(operateResult);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onSuccess(Object obj) {
                        C487480IxL data = (C487480IxL) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C485230Iti.LIZ(this.LIZIZ, "success", PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt(), data.LJFF, null, Intrinsics.areEqual(data.LJI, Boolean.TRUE), 8);
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("iv", data.LIZ);
                        sandboxJsonObject.put("encryptedData", data.LIZIZ);
                        sandboxJsonObject.put("cloudId", data.LIZJ);
                        String str3 = data.LIZLLL;
                        if (str3 != null && str3.length() != 0) {
                            sandboxJsonObject.put("code", data.LIZLLL);
                        }
                        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject(data.LJ);
                        C485230Iti c485230Iti5 = this.LIZIZ;
                        C487500IxN c487500IxN = new C487500IxN();
                        c487500IxN.LIZ.put("detail", sandboxJsonObject.toJson());
                        c487500IxN.LIZ.put("clue", sandboxJsonObject2.toJson());
                        c485230Iti5.callbackOk(c487500IxN.LIZ);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onBusinessError(Enum r12, ExtendDataFetchResult operateResult) {
                        PhoneNumberConstant$GetBindPhoneNumberFailType failType = (PhoneNumberConstant$GetBindPhoneNumberFailType) r12;
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        int i2 = C486990IwY.LIZ[failType.ordinal()];
                        boolean zAreEqual = false;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(operateResult.getErrMsg());
                                int iOptInt = jSONObjectSafeToJsonObj.optInt("errCode");
                                String errMsg = jSONObjectSafeToJsonObj.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "unknown server error");
                                C485230Iti c485230Iti5 = this.LIZIZ;
                                boolean enablePhoneNumberAuthOpt = PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt();
                                C487480IxL c487480IxL = (C487480IxL) operateResult.getData();
                                if (c487480IxL != null) {
                                    zAreEqual = Intrinsics.areEqual(c487480IxL.LJI, Boolean.TRUE);
                                }
                                C485230Iti.LIZ(c485230Iti5, "fail", enablePhoneNumberAuthOpt, false, errMsg, zAreEqual, 4);
                                C485230Iti c485230Iti6 = this.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
                                c485230Iti6.callbackFail(errMsg, iOptInt + 21000);
                                return;
                            }
                            return;
                        }
                        C485230Iti c485230Iti7 = this.LIZIZ;
                        boolean enablePhoneNumberAuthOpt2 = PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt();
                        C487480IxL c487480IxL2 = (C487480IxL) operateResult.getData();
                        if (c487480IxL2 != null) {
                            zAreEqual = Intrinsics.areEqual(c487480IxL2.LJI, Boolean.TRUE);
                        }
                        C485230Iti.LIZ(c485230Iti7, "fail", enablePhoneNumberAuthOpt2, false, "platform auth deny", zAreEqual, 4);
                        this.LIZIZ.callbackPlatformAuthDeny();
                    }
                });
            }
        });
    }

    public AbstractC487660Ixd(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
