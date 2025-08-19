package com.bytedance.android.live.lynx.ui.replay;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class ReplayVideoLynxView$$MethodInvoker implements LynxUIMethodInvoker<ReplayVideoLynxView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(ReplayVideoLynxView replayVideoLynxView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -858075181:
                if (str.equals("enterRoom")) {
                    replayVideoLynxView.enterRoom();
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    replayVideoLynxView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    replayVideoLynxView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    replayVideoLynxView.mute(readableMap);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    replayVideoLynxView.play(readableMap);
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    replayVideoLynxView.seek(readableMap);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    replayVideoLynxView.pause(readableMap);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    replayVideoLynxView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    replayVideoLynxView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    replayVideoLynxView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    replayVideoLynxView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    replayVideoLynxView.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
