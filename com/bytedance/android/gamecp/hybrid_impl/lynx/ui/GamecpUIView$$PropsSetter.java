package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter;

/* loaded from: classes35.dex */
public class GamecpUIView$$PropsSetter extends UIView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        GamecpUIView gamecpUIView = (GamecpUIView) lynxBaseUI;
        str.getClass();
        if (!str.equals("tracker-node")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            gamecpUIView.setTrackData(stylesDiffMap.getMap(str));
        }
    }
}
