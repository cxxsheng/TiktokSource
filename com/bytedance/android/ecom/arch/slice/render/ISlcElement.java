package com.bytedance.android.ecom.arch.slice.render;

import X.C1895850zKG;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

@JsonAdapter(SlcTypeAdapterFactory.class)
/* loaded from: classes53.dex */
public interface ISlcElement extends Serializable {
    Map<String, IAction> getAction();

    Map<String, Object> getActiveStyle();

    Map<String, List<C1895850zKG>> getAnimations();

    Map<String, Object> getAttr();

    IAction getClickAction();

    SlcTemplateConfig getConfig();

    List<SlcElement> getElements();

    IAction getLongClickAction();

    SlcTemplateMeta getMeta();

    Map<String, Object> getProps();

    Map<String, Object> getStyle();

    String getType();
}
