package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.render.elements.SlcTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

@JsonAdapter(SlcTypeAdapterFactory.class)
/* loaded from: classes53.dex */
public interface IAction extends Serializable {
    List<IAction> getActions();

    boolean getDisable();

    float getExposureThreshold();

    Map<String, Object> getParams();

    long getScrollCallbackThreshold();

    String getType();
}
