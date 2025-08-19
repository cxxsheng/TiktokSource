package com.bytedance.android.live.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.ui.image.UIImage$$PropsSetter;

/* loaded from: classes32.dex */
public class CustomUiImage$$PropsSetter extends UIImage$$PropsSetter {
    @Override // com.lynx.tasm.ui.image.UIImage$$PropsSetter, com.lynx.tasm.behavior.ui.image.AbsUIImage$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        CustomUiImage customUiImage = (CustomUiImage) lynxBaseUI;
        str.getClass();
        if (!str.equals("fade-duration")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            customUiImage.setFadeDuration(stylesDiffMap.getInt(str, 0));
        }
    }
}
