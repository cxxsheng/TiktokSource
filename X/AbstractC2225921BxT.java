package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.LynxModalEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225921BxT extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void LIZ(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21101, 1, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C2225941BxV c2225941BxV = new C2225941BxV(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225941BxV.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C2225951BxW c2225951BxW = (C2225951BxW) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LynxModalEventHelper.LIZ(c2225951BxW.LIZ, null, c2225941BxV.LIZIZ, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.START, null, c2225941BxV.LIZJ);
        ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).openLynxModal(c2225951BxW.LIZ, c2225941BxV.LIZIZ, c2225941BxV.LIZJ, new LynxModalCallback() { // from class: X.1BxU
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
            public final void onResponse(Integer num, String str) {
                String str2;
                if (num != null) {
                    if (num.intValue() == 100) {
                        if (!TextUtils.isEmpty(str)) {
                            String str3 = C2225951BxW.LIZIZ;
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            C2225951BxW.LIZIZ = str2;
                            C2225951BxW c2225951BxW2 = c2225951BxW;
                            C2225961BxX c2225961BxX = new C2225961BxX();
                            c2225961BxX.LIZ.put("containerId", str);
                            c2225951BxW2.callbackOk(c2225961BxX.LIZ);
                            BdpAppContext bdpAppContext = c2225951BxW.LIZ;
                            String str4 = C2225951BxW.LIZIZ;
                            C2225941BxV c2225941BxV2 = c2225941BxV;
                            LynxModalEventHelper.LIZ(bdpAppContext, str4, c2225941BxV2.LIZIZ, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.SUCCESS, null, c2225941BxV2.LIZJ);
                            return;
                        }
                        c2225951BxW.LIZ("containerId is empty");
                        BdpAppContext bdpAppContext2 = c2225951BxW.LIZ;
                        C2225941BxV c2225941BxV3 = c2225941BxV;
                        LynxModalEventHelper.LIZ(bdpAppContext2, null, c2225941BxV3.LIZIZ, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.ERROR, "containerId is empty", c2225941BxV3.LIZJ);
                        return;
                    }
                    if (num.intValue() == 4) {
                        C2225951BxW c2225951BxW3 = c2225951BxW;
                        c2225951BxW3.callbackData(ApiCallbackData.Builder.createFail(c2225951BxW3.getApiName(), String.format("running lynx runtime count is over limit %s", str), 0, 2, "D").build());
                        BdpAppContext bdpAppContext3 = c2225951BxW.LIZ;
                        String str5 = c2225941BxV.LIZIZ;
                        LynxModalEventHelper.OPERATIONTYPE operationtype = LynxModalEventHelper.OPERATIONTYPE.OPEN;
                        LynxModalEventHelper.STAGE stage = LynxModalEventHelper.STAGE.ERROR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("running lynx runtime count is over limit ");
                        sb.append(str);
                        LynxModalEventHelper.LIZ(bdpAppContext3, null, str5, operationtype, stage, StringBuilderCache.release(sb), c2225941BxV.LIZJ);
                        return;
                    }
                }
                c2225951BxW.LIZ(str);
                BdpAppContext bdpAppContext4 = c2225951BxW.LIZ;
                C2225941BxV c2225941BxV4 = c2225941BxV;
                LynxModalEventHelper.LIZ(bdpAppContext4, null, c2225941BxV4.LIZIZ, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.ERROR, str, c2225941BxV4.LIZJ);
            }
        });
    }

    public AbstractC2225921BxT(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
