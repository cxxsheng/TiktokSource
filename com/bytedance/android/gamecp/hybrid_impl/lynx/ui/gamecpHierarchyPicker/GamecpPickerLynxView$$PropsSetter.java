package com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpHierarchyPicker;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes32.dex */
public class GamecpPickerLynxView$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        GamecpPickerLynxView gamecpPickerLynxView = (GamecpPickerLynxView) lynxBaseUI;
        str.getClass();
        if (!str.equals("items")) {
            if (!str.equals(MiPushMessage.KEY_TITLE)) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                gamecpPickerLynxView.setTitle(stylesDiffMap.getString(str));
                return;
            }
        }
        gamecpPickerLynxView.setItems(stylesDiffMap.getArray(str));
    }
}
