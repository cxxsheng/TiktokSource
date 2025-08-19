package com.bytedance.android.livesdk.chatroom.end.relax;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes16.dex */
public class TabLiveGuide$$PropsSetter extends UIGroup$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        TabLiveGuide tabLiveGuide = (TabLiveGuide) lynxBaseUI;
        str.getClass();
        if (!str.equals("currentPosition")) {
            if (!str.equals("roomId")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                tabLiveGuide.setRoomId(stylesDiffMap.getString(str));
                return;
            }
        }
        tabLiveGuide.setCurrentPosition(stylesDiffMap.getInt(str, 0));
    }
}
