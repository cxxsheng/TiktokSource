package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.GiftMessageBoardLinkmicParamModel;
import com.bytedance.android.live.browser.jsbridge.base.GiftMessageBoardLinkmicResultModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;

/* loaded from: classes8.dex */
public abstract class AbsGiftMessageBoardLinkmicMethod<P extends GiftMessageBoardLinkmicParamModel, R extends GiftMessageBoardLinkmicResultModel> extends BaseStatefulMethod<P, R> {
    public final String a = "giftMessageBoardLinkmic";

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
