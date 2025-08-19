package com.bytedance.android.live.lynx.ui;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class ECLynxLiveView$$MethodInvoker implements LynxUIMethodInvoker<ECLynxLiveView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(ECLynxLiveView eCLynxLiveView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -858075181:
                if (str.equals("enterRoom")) {
                    eCLynxLiveView.enterRoom(readableMap);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    eCLynxLiveView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    eCLynxLiveView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    eCLynxLiveView.play(readableMap);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    eCLynxLiveView.stop(readableMap);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    eCLynxLiveView.pause(readableMap);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    eCLynxLiveView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    eCLynxLiveView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 851129563:
                if (str.equals("sharePlayerToInner")) {
                    eCLynxLiveView.sharePlayerToInner();
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    eCLynxLiveView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    eCLynxLiveView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    eCLynxLiveView.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
