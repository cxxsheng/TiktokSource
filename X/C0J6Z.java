package X;

import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.auth.AuthContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0J6Z, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J6Z extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        final C490690J6a c490690J6a = new C490690J6a(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c490690J6a.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C490740J6f c490740J6f = (C490740J6f) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((AuthContextService) c490740J6f.LIZ.getService(AuthContextService.class)).authPreCheck("getUserTotalInfo", false, true, new C0JIZ() { // from class: X.0J6Y
            @Override // X.C0JIZ
            public final void LIZ(C487680Ixf result) {
                String string;
                Intrinsics.checkNotNullParameter(result, "result");
                int i = result.LIZ;
                if (i != 0) {
                    String str = "";
                    if (i != 3) {
                        C490740J6f c490740J6f2 = c490740J6f;
                        c490740J6f2.callbackData(ApiCallbackData.Builder.createFail(c490740J6f2.getApiName(), "", 21102, 2, "F").build());
                        return;
                    }
                    C490740J6f c490740J6f3 = c490740J6f;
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
                    c490740J6f3.callbackData(ApiCallbackData.Builder.createFail(c490740J6f3.getApiName(), String.format("errNo=%s, errMsg=%s", string, str), 21101, 1, "U").build());
                    return;
                }
                C490740J6f c490740J6f4 = c490740J6f;
                C490690J6a c490690J6a2 = c490690J6a;
                UserInfoManager userInfoManager = (UserInfoManager) c490740J6f4.LIZ.getService(UserInfoManager.class);
                JSONArray jSONArray = c490690J6a2.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.agreement");
                String str3 = c490690J6a2.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.desc");
                userInfoManager.getUserTotalInfo(jSONArray, str3, new SimpleDataFetchListenerWrapper<C0J6U>() { // from class: X.0J6V
                    {
                        super(this.LIZ);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                    public final void onSuccess(Object obj) {
                        C0J6U data = (C0J6U) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C490740J6f c490740J6f5 = this.LIZ;
                        C490770J6i c490770J6i = new C490770J6i();
                        c490770J6i.LIZ.put("userInfo", data.LIZ);
                        c490770J6i.LIZ.put("rawData", data.LIZIZ);
                        c490770J6i.LIZ.put("encryptedData", data.LIZJ);
                        c490770J6i.LIZ.put("iv", data.LIZLLL);
                        c490770J6i.LIZ.put("signature", data.LJ);
                        c490770J6i.LIZ.put("cloudId", data.LJFF);
                        c490770J6i.LIZ.put("phoneNumber", data.LJI);
                        c490770J6i.LIZ.put("did", data.LJII);
                        c490740J6f5.callbackOk(c490770J6i.LIZ);
                    }
                });
            }
        });
    }

    public C0J6Z(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
