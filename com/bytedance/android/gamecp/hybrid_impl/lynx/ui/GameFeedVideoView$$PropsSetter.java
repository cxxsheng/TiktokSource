package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes28.dex */
public class GameFeedVideoView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        GameFeedVideoView gameFeedVideoView = (GameFeedVideoView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1664511556:
                if (str.equals("video-data")) {
                    gameFeedVideoView.bindVideoData(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    gameFeedVideoView.setScaleType(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    gameFeedVideoView.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    gameFeedVideoView.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
