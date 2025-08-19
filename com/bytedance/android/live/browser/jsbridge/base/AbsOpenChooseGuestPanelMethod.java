package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.OpenChooseGuestPanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenChooseGuestPanelResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsOpenChooseGuestPanelMethod<P extends OpenChooseGuestPanelParamModel, R extends OpenChooseGuestPanelResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "openChooseGuestPanel";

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
