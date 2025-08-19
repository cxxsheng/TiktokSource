package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.contextservice.auth.AuthContextService;
import com.bytedance.bdp.app.miniapp.se.contextservice.verify.FacialVerifyService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC493920JIl extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C493930JIm c493930JIm = new C493930JIm(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c493930JIm.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C493950JIo c493950JIo = (C493950JIo) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final String str = c493930JIm.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.ticket");
        final String str2 = c493930JIm.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.scene");
        final String str3 = c493930JIm.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.certAppId");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            ((AuthContextService) c493950JIo.LIZ.getService(AuthContextService.class)).authPreCheck(c493950JIo.getApiName(), true, true, new C0JIZ() { // from class: X.0JIW
                @Override // X.C0JIZ
                public final void LIZ(C487680Ixf result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i = result.LIZ;
                    if (i != 0) {
                        String string = null;
                        String str4 = "";
                        if (i != 1) {
                            if (i != 3) {
                                C493950JIo c493950JIo2 = c493950JIo;
                                c493950JIo2.callbackData(ApiCallbackData.Builder.createFail(c493950JIo2.getApiName(), "", 21115, 13, "F").build());
                                return;
                            }
                            C493950JIo c493950JIo3 = c493950JIo;
                            Long l = result.LIZIZ;
                            if (l != null) {
                                string = l.toString();
                            }
                            String str5 = result.LIZJ;
                            if (str5 != null) {
                                str4 = str5;
                            }
                            c493950JIo3.callbackData(ApiCallbackData.Builder.createFail(c493950JIo3.getApiName(), String.format("errNo=%s, errMsg=%s", string, str4), 21114, 12, "U").build());
                            return;
                        }
                        c493950JIo.LIZIZ(2203, null, "");
                        return;
                    }
                    FacialVerifyService facialVerifyService = (FacialVerifyService) c493950JIo.LIZ.getService(FacialVerifyService.class);
                    String str6 = str;
                    String str7 = str2;
                    String str8 = str3;
                    final C493950JIo c493950JIo4 = c493950JIo;
                    facialVerifyService.startFacialRecognitionVerify(str6, str7, str8, new C0JIY() { // from class: X.0JIX
                        @Override // X.C0JIY
                        public final void LIZ(int i2, Integer num, String str9) {
                            c493950JIo4.LIZIZ(i2, num, str9);
                        }
                    });
                }
            });
            return;
        }
        C493940JIn c493940JIn = new C493940JIn();
        c493940JIn.LIZ.put("errCode", 2001);
        c493950JIo.LIZ("", c493940JIn.LIZ);
    }

    public AbstractC493920JIl(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }

    public final void LIZ(String str, SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 20000, 99, "D");
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }
}
