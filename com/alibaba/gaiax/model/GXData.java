package com.alibaba.gaiax.model;

import android.view.View;
import com.alibaba.gaiax.template.GXTemplateItem;

/* loaded from: classes46.dex */
public abstract class GXData {
    public Integer index;
    public String nodeId;
    public GXTemplateItem templateItem;
    public View view;

    public final Integer getIndex() {
        return this.index;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final GXTemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final View getView() {
        return this.view;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setNodeId(String str) {
        this.nodeId = str;
    }

    public final void setTemplateItem(GXTemplateItem gXTemplateItem) {
        this.templateItem = gXTemplateItem;
    }

    public final void setView(View view) {
        this.view = view;
    }
}
