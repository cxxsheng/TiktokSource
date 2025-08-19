package com.bytedance.android.live.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import java.io.UnsupportedEncodingException;

/* loaded from: classes48.dex */
public class LiveLynxAlphaPlayer$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws UnsupportedEncodingException {
        LiveLynxAlphaPlayer liveLynxAlphaPlayer = (LiveLynxAlphaPlayer) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2133601602:
                if (str.equals("keep-last-frame")) {
                    liveLynxAlphaPlayer.setKeepLastFrame(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    liveLynxAlphaPlayer.setPoster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    liveLynxAlphaPlayer.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    liveLynxAlphaPlayer.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 838895478:
                if (str.equals("last-frame")) {
                    liveLynxAlphaPlayer.setLastFrame(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    liveLynxAlphaPlayer.setAutoPlay(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
