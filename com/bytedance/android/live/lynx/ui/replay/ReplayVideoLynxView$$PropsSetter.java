package com.bytedance.android.live.lynx.ui.replay;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class ReplayVideoLynxView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NumberFormatException {
        Boolean boolValueOf;
        ReplayVideoLynxView replayVideoLynxView = (ReplayVideoLynxView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1544438277:
                if (str.equals("episode")) {
                    replayVideoLynxView.setEpisode(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    replayVideoLynxView.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    replayVideoLynxView.setPoster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    replayVideoLynxView.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -703404533:
                if (str.equals("autoshowcover")) {
                    replayVideoLynxView.setAutoShowCover(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    replayVideoLynxView.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 369508569:
                if (str.equals("enablelynxenterroom")) {
                    if (stylesDiffMap.isNull(str)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(stylesDiffMap.getBoolean(str, false));
                    }
                    replayVideoLynxView.setEnableEnterRoom(boolValueOf);
                    return;
                }
                break;
            case 810277771:
                if (str.equals("startposition")) {
                    replayVideoLynxView.setStartPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    replayVideoLynxView.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    replayVideoLynxView.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
