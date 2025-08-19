package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.LynxReportResponseParamModel;
import com.bytedance.android.live.browser.jsbridge.base.LynxReportResponseResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes8.dex */
public abstract class AbsLynxReportResponseMethod<P extends LynxReportResponseParamModel, R extends LynxReportResponseResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "lynxReportResponse";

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
