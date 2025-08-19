package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0JIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493950JIo extends AbstractC493920JIl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C493950JIo(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void LIZIZ(int i, Integer num, String str) {
        String str2 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode = ");
        sb.append(i);
        sb.append(", extraMsg = ");
        sb.append(str2);
        BdpLogger.i("StartFacialRecognitionVerify", StringBuilderCache.release(sb));
        C493940JIn c493940JIn = new C493940JIn();
        c493940JIn.LIZ.put("errCode", Integer.valueOf(i));
        c493940JIn.LIZ.put("verifyResult", str2);
        SandboxJsonObject sandboxJsonObject = c493940JIn.LIZ;
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().errCode(errCode…yResult(extraMsg).build()");
        StringBuilder sb2 = new StringBuilder();
        if (num != null) {
            sb2.append(num.intValue());
            sb2.append(" ");
        }
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            if (i != 1001) {
                if (i != 1100) {
                    if (i != 2001) {
                        if (i != 2100) {
                            if (i != 2203) {
                                if (i != 3001) {
                                    if (i != 3100) {
                                        if (i != 3200) {
                                            if (i != 3999) {
                                                if (i != 4001) {
                                                    if (i != 2200) {
                                                        if (i != 2201) {
                                                            str2 = "service error";
                                                        } else {
                                                            str2 = "user denied camera permission";
                                                        }
                                                    } else {
                                                        str2 = "user deny";
                                                    }
                                                } else {
                                                    str2 = "feature is not support in app";
                                                }
                                            } else {
                                                str2 = "facial recognition failed";
                                            }
                                        } else {
                                            str2 = "cancel";
                                        }
                                    } else {
                                        str2 = "user name or id card error";
                                    }
                                } else {
                                    str2 = "user action error";
                                }
                            } else {
                                str2 = "user cancel login";
                            }
                        } else {
                            str2 = "network error";
                        }
                    } else {
                        str2 = "invalid params";
                    }
                } else {
                    str2 = "run out of credit";
                }
            } else {
                str2 = "no permission";
            }
        }
        sb2.append(str2);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.append(\n  …   }\n        ).toString()");
        switch (i) {
            case 0:
                callbackOk(sandboxJsonObject);
                break;
            case 1001:
                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10101, 83, "D");
                builderCreateFail.responseData(sandboxJsonObject);
                callbackData(builderCreateFail.build());
                break;
            case 1100:
                ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21101, 1, "U");
                builderCreateFail2.responseData(sandboxJsonObject);
                callbackData(builderCreateFail2.build());
                break;
            case 1200:
                ApiCallbackData.Builder builderCreateFail3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21102, 2, "F");
                builderCreateFail3.responseData(sandboxJsonObject);
                callbackData(builderCreateFail3.build());
                break;
            case 1300:
                ApiCallbackData.Builder builderCreateFail4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21110, 8, "U");
                builderCreateFail4.responseData(sandboxJsonObject);
                callbackData(builderCreateFail4.build());
                break;
            case 1400:
                ApiCallbackData.Builder builderCreateFail5 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10104, 86, "D");
                builderCreateFail5.responseData(sandboxJsonObject);
                callbackData(builderCreateFail5.build());
                break;
            case 1500:
                ApiCallbackData.Builder builderCreateFail6 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21111, 9, "U");
                builderCreateFail6.responseData(sandboxJsonObject);
                callbackData(builderCreateFail6.build());
                break;
            case 1600:
                ApiCallbackData.Builder builderCreateFail7 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21112, 10, "U");
                builderCreateFail7.responseData(sandboxJsonObject);
                callbackData(builderCreateFail7.build());
                break;
            case 1700:
                ApiCallbackData.Builder builderCreateFail8 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 20000, 99, "D");
                builderCreateFail8.responseData(sandboxJsonObject);
                callbackData(builderCreateFail8.build());
                break;
            case 1800:
                ApiCallbackData.Builder builderCreateFail9 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21113, 11, "U");
                builderCreateFail9.responseData(sandboxJsonObject);
                callbackData(builderCreateFail9.build());
                break;
            case 1900:
                ApiCallbackData.Builder builderCreateFail10 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10301, 87, "D");
                builderCreateFail10.responseData(sandboxJsonObject);
                callbackData(builderCreateFail10.build());
                break;
            case 2001:
                LIZ(string, sandboxJsonObject);
                break;
            case 2100:
                ApiCallbackData.Builder builderCreateFail11 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21103, 3, "U");
                builderCreateFail11.responseData(sandboxJsonObject);
                callbackData(builderCreateFail11.build());
                break;
            case 2200:
                ApiCallbackData.Builder builderCreateFail12 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10200, 90, "U");
                builderCreateFail12.responseData(sandboxJsonObject);
                callbackData(builderCreateFail12.build());
                break;
            case 2201:
                ApiCallbackData.Builder builderCreateFail13 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10208, 90, "U");
                builderCreateFail13.responseData(sandboxJsonObject);
                callbackData(builderCreateFail13.build());
                break;
            case 2202:
                callbackPrivacyScopeBeyond();
                break;
            case 2203:
                ApiCallbackData.Builder builderCreateFail14 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21104, 95, "U");
                builderCreateFail14.responseData(sandboxJsonObject);
                callbackData(builderCreateFail14.build());
                break;
            case 2204:
                callbackPrivacyAuthDeny();
                break;
            case 3001:
                ApiCallbackData.Builder builderCreateFail15 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21105, 4, "U");
                builderCreateFail15.responseData(sandboxJsonObject);
                callbackData(builderCreateFail15.build());
                break;
            case 3100:
                ApiCallbackData.Builder builderCreateFail16 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21106, 5, "U");
                builderCreateFail16.responseData(sandboxJsonObject);
                callbackData(builderCreateFail16.build());
                break;
            case 3200:
                ApiCallbackData.Builder builderCreateFail17 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21108, 7, "U");
                builderCreateFail17.responseData(sandboxJsonObject);
                callbackData(builderCreateFail17.build());
                break;
            case 3999:
                ApiCallbackData.Builder builderCreateFail18 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 21107, 6, "F");
                builderCreateFail18.responseData(sandboxJsonObject);
                callbackData(builderCreateFail18.build());
                break;
            case 4001:
                ApiCallbackData.Builder builderCreateFail19 = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", string), 10301, 87, "D");
                builderCreateFail19.responseData(sandboxJsonObject);
                callbackData(builderCreateFail19.build());
                break;
            default:
                callbackUnknownError("startFacialRecognitionVerify");
                break;
        }
    }
}
