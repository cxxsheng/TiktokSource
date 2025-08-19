package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.AlertCheckDialogParamModel;
import com.bytedance.android.live.browser.jsbridge.base.AlertCheckDialogResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes25.dex */
public abstract class AbsAlertCheckDialogMethod<P extends AlertCheckDialogParamModel, R extends AlertCheckDialogResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "alertCheckDialog";

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    public final String getMethodName() {
        return this.a;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public PermissionGroup getPermissionGroup() {
        return PermissionGroup.PROTECTED;
    }
}
