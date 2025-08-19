package com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes32.dex */
public class GamecpWaveProgressLynxView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        GamecpWaveProgressLynxView gamecpWaveProgressLynxView = (GamecpWaveProgressLynxView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1354842768:
                if (str.equals("colors")) {
                    gamecpWaveProgressLynxView.setColors(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    gamecpWaveProgressLynxView.setProgress(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case -814111454:
                if (str.equals("gradient-direction")) {
                    gamecpWaveProgressLynxView.setGradientDirection(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
