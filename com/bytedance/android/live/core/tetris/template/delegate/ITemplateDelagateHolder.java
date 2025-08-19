package com.bytedance.android.live.core.tetris.template.delegate;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import java.util.List;

/* loaded from: classes34.dex */
public interface ITemplateDelagateHolder {
    List<BaseTemplateDelegate<? extends LayerContext>> getAllDelagete();

    BaseTemplateDelegate<? extends LayerContext> getDeleagte(Class<? extends BaseTemplateDelegate<? extends LayerContext>> cls);
}
