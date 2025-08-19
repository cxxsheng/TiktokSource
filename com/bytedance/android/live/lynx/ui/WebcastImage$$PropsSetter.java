package com.bytedance.android.live.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes32.dex */
public class WebcastImage$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        WebcastImage webcastImage = (WebcastImage) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case 114148:
                if (str.equals("src")) {
                    webcastImage.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 371164613:
                if (str.equals("fade-duration")) {
                    webcastImage.setFadeDuration(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1615004818:
                if (str.equals("auto-play")) {
                    webcastImage.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
