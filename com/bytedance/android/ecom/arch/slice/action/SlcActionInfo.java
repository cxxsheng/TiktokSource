package com.bytedance.android.ecom.arch.slice.action;

import X.C361080Dyx;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;

/* loaded from: classes53.dex */
public final class SlcActionInfo {
    public final IAction action;
    public final C361080Dyx preHandleInfo;
    public final View targetView;
    public final SlcTemplateViewInfo templateViewInfo;

    public final IAction getAction() {
        return this.action;
    }

    public final C361080Dyx getPreHandleInfo() {
        return this.preHandleInfo;
    }

    public final View getTargetView() {
        return this.targetView;
    }

    public final SlcTemplateViewInfo getTemplateViewInfo() {
        return this.templateViewInfo;
    }

    public final String getActionType() {
        return this.action.getType();
    }

    public SlcActionInfo(IAction iAction, SlcTemplateViewInfo slcTemplateViewInfo, View view, C361080Dyx c361080Dyx) {
        this.action = iAction;
        this.templateViewInfo = slcTemplateViewInfo;
        this.targetView = view;
        this.preHandleInfo = c361080Dyx;
    }
}
