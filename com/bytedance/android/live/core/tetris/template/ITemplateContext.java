package com.bytedance.android.live.core.tetris.template;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;

/* loaded from: classes34.dex */
public interface ITemplateContext {
    boolean canTemplateElementLoad(String str);

    boolean canUseTemplate();

    boolean hasFuncId(String str);

    boolean isTemplateComponentSwitchOpen(String str);

    boolean needHideOldElement(ElementType elementType);

    ElementConstraint.Anchor replaceAnchorIfNeed(ElementConstraint.Anchor anchor);
}
