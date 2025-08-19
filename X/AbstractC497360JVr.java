package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497360JVr extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackInvalidParam(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 20000, 99, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C497370JVs c497370JVs = new C497370JVs(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c497370JVs.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C497260JVh c497260JVh = (C497260JVh) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList();
        int length = c497370JVs.LJI.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = c497370JVs.LJI.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("content index=");
                sb.append(i);
                sb.append(" is null");
                c497260JVh.callbackInvalidParam(StringBuilderCache.release(sb));
                return;
            }
            if (!jSONObjectOptJSONObject.has("itemId")) {
                c497260JVh.callbackInvalidParam("itemId is null");
                return;
            }
            if (!jSONObjectOptJSONObject.has("icon")) {
                c497260JVh.callbackInvalidParam("icon is null");
                return;
            }
            if (!jSONObjectOptJSONObject.has("desc")) {
                c497260JVh.callbackInvalidParam("desc is null");
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("itemId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"itemId\")");
            String strOptString2 = jSONObjectOptJSONObject.optString("icon");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"icon\")");
            String strOptString3 = jSONObjectOptJSONObject.optString("desc");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"desc\")");
            arrayList.add(new CustomDialogContentData(strOptString, strOptString2, strOptString3));
        }
        String str = c497370JVs.LJ;
        if (str == null) {
            str = "all";
        }
        String str2 = c497370JVs.LIZIZ;
        if (str2 == null) {
            str2 = "确认返回上一级吗";
        }
        String str3 = c497370JVs.LIZJ;
        if (str3 == null) {
            str3 = "取消";
        }
        String str4 = c497370JVs.LIZLLL;
        if (str4 == null) {
            str4 = "继续返回";
        }
        Boolean bool = c497370JVs.LJFF;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig = new CustomDialogBeforeUnloadConfig(true, str, str2, str3, str4, bool.booleanValue());
        customDialogBeforeUnloadConfig.setContentData(arrayList);
        ((BasicUiService) c497260JVh.LIZ.getService(BasicUiService.class)).enableCustomDialogConfigBeforeUnload(customDialogBeforeUnloadConfig, new ResultCallback() { // from class: X.0JVu
            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
            public final void onSucceed() {
                callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
            public final void onFailed(int i2, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            callbackInternalError(extraMsg);
                            return;
                        } else {
                            C497260JVh c497260JVh2 = c497260JVh;
                            c497260JVh2.callbackData(ApiCallbackData.Builder.createFail(c497260JVh2.getApiName(), "block by frequency", 20001, 1, "F").build());
                            return;
                        }
                    }
                    callbackFeatureNotSupport();
                    return;
                }
                callbackInvalidParam(extraMsg);
            }
        });
    }

    public AbstractC497360JVr(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
