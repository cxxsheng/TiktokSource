package com.bytedance.android.livesdk.chatroom.end.relax;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class DynamicComp$$MethodInvoker implements LynxUIMethodInvoker<DynamicComp> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(DynamicComp dynamicComp, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -1590540871:
                if (str.equals("endLiveFragmentHide")) {
                    dynamicComp.endLiveFragmentHide(readableMap, callback);
                    return;
                }
                break;
            case -1590213772:
                if (str.equals("endLiveFragmentShow")) {
                    dynamicComp.endLiveFragmentShow(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    dynamicComp.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    dynamicComp.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -119959991:
                if (str.equals("endLiveHide")) {
                    dynamicComp.endLiveHide(readableMap, callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    dynamicComp.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    dynamicComp.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    dynamicComp.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    dynamicComp.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    dynamicComp.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
