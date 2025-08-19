package com.bytedance.android.ecom.arch.slice.render;

import java.util.Map;

/* loaded from: classes53.dex */
public interface ISlcTemplateProvider {
    void loadTemplate(SlcCreateViewInfo slcCreateViewInfo, Map<String, ? extends Object> map, ISlcTemplateCreateListener iSlcTemplateCreateListener);

    void release();
}
