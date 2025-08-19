package com.bytedance.android.ecom.arch.slice.render;

import X.C1896200zKp;
import X.InterfaceC1896370zL6;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes32.dex */
public final class SlcTemplateViewInfo {
    public static final C1896200zKp Companion = new C1896200zKp();
    public static ArrayList<InterfaceC1896370zL6> createListeners;
    public Map<String, ? extends Object> extra;
    public final View rootView;
    public final SlcTemplateContext templateContext;

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final SlcTemplateContext getTemplateContext() {
        return this.templateContext;
    }

    public final View getView() {
        return this.rootView;
    }

    public final ISlcElement getSlcElement() {
        BaseSlcViewManager<?> root$slice_render_release = this.templateContext.getRoot$slice_render_release();
        if (root$slice_render_release != null) {
            return root$slice_render_release.getElement();
        }
        return null;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setActionHandler(ISlcActionHandler iSlcActionHandler) {
        this.templateContext.setActionHandler(iSlcActionHandler);
    }

    public final void bindData(Map<String, ? extends Object> map, String str) {
        this.templateContext.bindData$slice_render_release(map, str);
    }

    public SlcTemplateViewInfo(SlcTemplateContext slcTemplateContext, View view) {
        this.templateContext = slcTemplateContext;
        this.rootView = view;
        slcTemplateContext.setTemplateViewInfo$slice_render_release(this);
    }
}
