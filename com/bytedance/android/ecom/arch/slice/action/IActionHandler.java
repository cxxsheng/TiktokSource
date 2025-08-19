package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.action.IAction;

/* loaded from: classes53.dex */
public interface IActionHandler<Action extends IAction> {
    void handle(ActionContext actionContext, Action action, ActionUIContext actionUIContext, ExecuteContext executeContext);
}
