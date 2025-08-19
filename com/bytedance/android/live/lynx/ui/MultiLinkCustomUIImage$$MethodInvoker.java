package com.bytedance.android.live.lynx.ui;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class MultiLinkCustomUIImage$$MethodInvoker implements LynxUIMethodInvoker<MultiLinkCustomUIImage> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(MultiLinkCustomUIImage multiLinkCustomUIImage, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -1296995794:
                if (str.equals("pauseAnimation")) {
                    multiLinkCustomUIImage.pauseAnimation(readableMap, callback);
                    return;
                }
                break;
            case -991382497:
                if (str.equals("startAnimate")) {
                    multiLinkCustomUIImage.startAnimate();
                    return;
                }
                break;
            case -893184606:
                if (str.equals("stopAnimation")) {
                    multiLinkCustomUIImage.stopAnimation(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    multiLinkCustomUIImage.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    multiLinkCustomUIImage.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    multiLinkCustomUIImage.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    multiLinkCustomUIImage.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1236882903:
                if (str.equals("resumeAnimation")) {
                    multiLinkCustomUIImage.resumeAnimation(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    multiLinkCustomUIImage.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    multiLinkCustomUIImage.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    multiLinkCustomUIImage.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
