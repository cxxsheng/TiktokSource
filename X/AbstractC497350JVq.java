package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC497350JVq extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackInvalidParam(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 20000, 99, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C497380JVt c497380JVt = new C497380JVt(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c497380JVt.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C497280JVj c497280JVj = (C497280JVj) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList();
        int length = c497380JVt.LIZLLL.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = c497380JVt.LIZLLL.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("content index=");
                sb.append(i);
                sb.append(" is null");
                c497280JVj.callbackInvalidParam(StringBuilderCache.release(sb));
                return;
            }
            if (!jSONObjectOptJSONObject.has("itemId")) {
                c497280JVj.callbackInvalidParam("itemId is null");
                return;
            }
            if (!jSONObjectOptJSONObject.has("icon")) {
                c497280JVj.callbackInvalidParam("icon is null");
                return;
            }
            if (!jSONObjectOptJSONObject.has("desc")) {
                c497280JVj.callbackInvalidParam("desc is null");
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
        BasicUiService basicUiService = (BasicUiService) c497280JVj.LIZ.getService(BasicUiService.class);
        String str = c497380JVt.LIZIZ;
        Boolean bool = c497380JVt.LIZJ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.hasMore");
        basicUiService.updateCustomDialogDataBeforeUnload(str, bool.booleanValue(), arrayList, new ResultCallback() { // from class: X.0JVn
            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
            public final void onSucceed() {
                callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
            public final void onFailed(int i2, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i2 == 2) {
                    callbackInvalidParam(extraMsg);
                } else if (i2 == 2) {
                    C497280JVj c497280JVj2 = c497280JVj;
                    c497280JVj2.callbackData(ApiCallbackData.Builder.createFail(c497280JVj2.getApiName(), "page not set  enableDialogBeforeUnload", 20001, 1, "D").build());
                } else {
                    callbackInternalError(extraMsg);
                }
            }
        });
    }

    public AbstractC497350JVq(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
