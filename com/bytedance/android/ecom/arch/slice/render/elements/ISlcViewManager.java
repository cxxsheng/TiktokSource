package com.bytedance.android.ecom.arch.slice.render.elements;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes53.dex */
public interface ISlcViewManager {
    Object LIZ(String str);

    void collectStorageWithKey(String str, ArrayList<Object> arrayList);

    Map<String, Object> getDataCtx();

    ISlcElement getElement();

    String getKey();

    ISlcViewGroupManager getParent();

    SlcTemplateContext getTemplateContext();

    View getView();
}
