package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.StartGuestBattleParamModel;
import com.bytedance.android.live.browser.jsbridge.base.StartGuestBattleResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsStartGuestBattleMethod<P extends StartGuestBattleParamModel, R extends StartGuestBattleResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "startGuestBattle";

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
