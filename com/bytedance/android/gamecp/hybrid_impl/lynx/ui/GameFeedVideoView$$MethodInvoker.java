package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class GameFeedVideoView$$MethodInvoker implements LynxUIMethodInvoker<GameFeedVideoView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(GameFeedVideoView gameFeedVideoView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    gameFeedVideoView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    gameFeedVideoView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    gameFeedVideoView.play();
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    gameFeedVideoView.seek(readableMap);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    gameFeedVideoView.stop();
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    gameFeedVideoView.pause();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    gameFeedVideoView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 646865659:
                if (str.equals("playFeedVideoIfNeeded")) {
                    gameFeedVideoView.playFeedVideoIfNeeded();
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    gameFeedVideoView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    gameFeedVideoView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    gameFeedVideoView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    gameFeedVideoView.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
