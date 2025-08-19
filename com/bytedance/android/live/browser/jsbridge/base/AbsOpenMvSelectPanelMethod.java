package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.OpenMvSelectPanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenMvSelectPanelResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsOpenMvSelectPanelMethod<P extends OpenMvSelectPanelParamModel, R extends OpenMvSelectPanelResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "openMvSelectPanel";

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
