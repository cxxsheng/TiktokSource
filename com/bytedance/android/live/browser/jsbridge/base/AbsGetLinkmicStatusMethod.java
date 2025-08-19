package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusParamModel;
import com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsGetLinkmicStatusMethod<P extends GetLinkmicStatusParamModel, R extends GetLinkmicStatusResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "getLinkmicStatus";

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
