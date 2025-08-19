package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.SendGiftPlayerEventParamModel;
import com.bytedance.android.live.browser.jsbridge.base.SendGiftPlayerEventResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes52.dex */
public abstract class AbsSendGiftPlayerEventMethod<P extends SendGiftPlayerEventParamModel, R extends SendGiftPlayerEventResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "sendGiftPlayerEvent";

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
