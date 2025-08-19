package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.ReportLinkmicStatusParamModel;
import com.bytedance.android.live.browser.jsbridge.base.ReportLinkmicStatusResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsReportLinkmicStatusMethod<P extends ReportLinkmicStatusParamModel, R extends ReportLinkmicStatusResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "reportLinkmicStatus";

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
