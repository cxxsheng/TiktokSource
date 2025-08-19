package X;

import X.C1476010oP6;
import X.C1476030oP8;
import X.C1621630sBy;
import X.InterfaceC1475940oOz;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudConstant$Method;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$ClientResultType;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Arrays;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476000oP5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function1 onSuccess, final CloudExecutor cloudExecutor, final Function2 onFail) {
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ALogger.i("CLoudLoginService_login", "login start");
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            cloudExecutor.LIZLLL().LIZIZ("https://ma.zijieapi.com", CloudConstant$Method.GET, "/api/apps/v3/login/", MapsKt__MapsKt.mapOf(TuplesKt.to("X-Tma-Host-Sessionid", C1476040oP9.LIZIZ), TuplesKt.to("X-Tma-Host-Deviceid", C1476040oP9.LIZ)), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appid", cloudExecutor.LIZ)), null, 0L, true, new Function4<Integer, String, JSONObject, String, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.cloud.CloudLoginService$login$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, JSONObject jSONObject, String str2) throws JSONException {
                    boolean z;
                    int iIntValue = num.intValue();
                    String reason = str;
                    String data = str2;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(jSONObject, "<unused var>");
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (200 <= iIntValue && iIntValue < 300) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        JSONObject jSONObject2 = new JSONObject(data);
                        int i = JSONObjectProtectorUtils.getInt(jSONObject2, "err_no");
                        JSONObject json = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                        Intrinsics.checkNotNull(json);
                        Intrinsics.checkNotNullParameter(json, "json");
                        C1476030oP8 c1476030oP8 = new C1476030oP8(JSONObjectProtectorUtils.getBoolean(json, "isLogin"));
                        c1476030oP8.LIZIZ = json.optString("code", null);
                        c1476030oP8.LIZJ = json.optString("anonymousCode", null);
                        String strOptString = json.optString("cloudCode");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        c1476030oP8.LIZLLL = strOptString;
                        String strOptString2 = json.optString("cloudACode");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        c1476030oP8.LJ = strOptString2;
                        C1476010oP6 c1476010oP6 = new C1476010oP6(i, c1476030oP8);
                        c1476010oP6.LIZJ = jSONObject2.optString("err_tips", null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("response: ");
                        sb.append(c1476010oP6);
                        ALogger.d("CLoudLoginService_login", StringBuilderCache.release(sb));
                        if (c1476010oP6.LIZ == CloudResultType$OpenPlatformServerResultType.Success.getErrNo()) {
                            ALogger.i("CLoudLoginService_login", "login success");
                            Function1<JSONObject, Unit> function1 = onSuccess;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("loginCode", c1476010oP6.LIZIZ.LIZIZ);
                            jSONObject3.put("isLogin", c1476010oP6.LIZIZ.LIZ);
                            jSONObject3.put("anonymousCode", c1476010oP6.LIZIZ.LIZJ);
                            function1.invoke(jSONObject3);
                            if ((!StringsKt__StringsKt.isBlank(c1476010oP6.LIZIZ.LIZLLL)) || (!StringsKt__StringsKt.isBlank(c1476010oP6.LIZIZ.LJ))) {
                                ALogger.i("CLoudLoginService_login", "isCloudLogin");
                                final CloudExecutor cloudExecutor2 = cloudExecutor;
                                C1476030oP8 c1476030oP82 = c1476010oP6.LIZIZ;
                                String cloudCode = c1476030oP82.LIZLLL;
                                String cloudACode = c1476030oP82.LJ;
                                int i2 = CloudExecutor.LIZLLL;
                                final InterfaceC1475940oOz interfaceC1475940oOz = new InterfaceC1475940oOz() { // from class: X.0oOw
                                    @Override // X.InterfaceC1475940oOz
                                    public final void onSuccess() {
                                        ALogger.d("CloudExecutor_CloudRequestListener", "onSuccess");
                                    }

                                    @Override // X.InterfaceC1475940oOz
                                    public final void LIZ(CloudResultType$ClientResultType cloudResultType$ClientResultType, String str3) {
                                        C1475920oOx.LIZ(cloudResultType$ClientResultType, str3);
                                    }
                                };
                                cloudExecutor2.getClass();
                                Intrinsics.checkNotNullParameter(cloudCode, "cloudCode");
                                Intrinsics.checkNotNullParameter(cloudACode, "cloudACode");
                                cloudExecutor2.LIZLLL().LIZIZ("https://dycloud.volces.com", CloudConstant$Method.GET, "/api/gateway/cloudcode2session/", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("X-TT-APPID", cloudExecutor2.LIZ)), MapsKt__MapsKt.mapOf(TuplesKt.to("cloud_code", cloudCode), TuplesKt.to("cloud_acode", cloudACode)), null, 0L, true, new Function4<Integer, String, JSONObject, String, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor$cloudCodeToSession$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num2, String str3, JSONObject jSONObject4, String str4) throws JSONException {
                                        int iIntValue2 = num2.intValue();
                                        String reason2 = str3;
                                        String data2 = str4;
                                        Intrinsics.checkNotNullParameter(reason2, "reason");
                                        Intrinsics.checkNotNullParameter(jSONObject4, "<unused var>");
                                        Intrinsics.checkNotNullParameter(data2, "data");
                                        cloudExecutor2.LIZJ(iIntValue2, reason2, data2, interfaceC1475940oOz, false);
                                        return Unit.INSTANCE;
                                    }
                                }, new ALambdaS914S0100000_30(interfaceC1475940oOz, 523));
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fail server error: errNo = ");
                            sb2.append(c1476010oP6.LIZ);
                            sb2.append(", errMsg = ");
                            sb2.append(c1476010oP6.LIZJ);
                            ALogger.i("CLoudLoginService_login", StringBuilderCache.release(sb2));
                            Function2<CloudResultType$ClientResultType, String, Unit> function2 = onFail;
                            CloudResultType$ClientResultType cloudResultType$ClientResultType = CloudResultType$ClientResultType.ServerError;
                            String str3 = String.format(cloudResultType$ClientResultType.getErrMsg(), Arrays.copyOf(new Object[]{c1476010oP6.LIZJ, Integer.valueOf(c1476010oP6.LIZ)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            function2.invoke(cloudResultType$ClientResultType, str3);
                        }
                    } else {
                        CloudResultType$ClientResultType cloudResultType$ClientResultType2 = CloudResultType$ClientResultType.NetworkUnavailable;
                        String str4 = String.format(cloudResultType$ClientResultType2.getErrMsg(), Arrays.copyOf(new Object[]{reason, Integer.valueOf(iIntValue)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                        Function2<CloudResultType$ClientResultType, String, Unit> function22 = onFail;
                        if (iIntValue != -1 || !NetworkUtils.LJ(C1621630sBy.LJI())) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("nativeNetworkError: ");
                            sb3.append((Object) null);
                            ALogger.i("CloudNetworkUtil_createNetworkError", StringBuilderCache.release(sb3));
                            cloudResultType$ClientResultType2 = CloudResultType$ClientResultType.NetworkError;
                        }
                        function22.invoke(cloudResultType$ClientResultType2, str4);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("fail network err: statusCode = ");
                        sb4.append(iIntValue);
                        sb4.append(", errMsg = ");
                        sb4.append(str4);
                        ALogger.d("CLoudLoginService_login", StringBuilderCache.release(sb4));
                    }
                    return Unit.INSTANCE;
                }
            }, new ALambdaS914S0100000_30(onFail, (Function2<? super CloudResultType$ClientResultType, ? super String, Unit>) 527));
        } else {
            ALogger.i("CLoudLoginService_login", "host not login");
            onFail.invoke(CloudResultType$ClientResultType.NotLogin, "not login");
        }
    }
}
