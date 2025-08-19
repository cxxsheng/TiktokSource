package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.GetGiftMessageBoardPanelParamResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.google.gson.JsonObject;

/* loaded from: classes52.dex */
public abstract class AbsGetGiftMessageBoardPanelParamMethod<P extends JsonObject, R extends GetGiftMessageBoardPanelParamResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "getGiftMessageBoardPanelParam";

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    public final String getMethodName() {
        return this.a;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public PermissionGroup getPermissionGroup() {
        return PermissionGroup.PRIVATE;
    }
}
