package com.bytedance.android.livesdk.chatroom.end.relax;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes16.dex */
public class DynamicComp$$PropsSetter extends UIGroup$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        DynamicComp dynamicComp = (DynamicComp) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2057592119:
                if (str.equals("showXTabComp")) {
                    dynamicComp.setShowXTabComp(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -971181392:
                if (str.equals("anchorId")) {
                    dynamicComp.setAnchorId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -925319338:
                if (str.equals("roomId")) {
                    dynamicComp.setRoomId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1944335495:
                if (str.equals("isFollowing")) {
                    dynamicComp.setIsFollowing(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
