package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class GamecpUIView$$MethodInvoker implements LynxUIMethodInvoker<GamecpUIView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(GamecpUIView gamecpUIView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    gamecpUIView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    gamecpUIView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -256783241:
                if (str.equals("reportTrack")) {
                    gamecpUIView.reportTrack(readableMap, callback);
                    return;
                }
                break;
            case 16038373:
                if (str.equals("getAllReportParams")) {
                    gamecpUIView.getAllReportParams(readableMap, callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    gamecpUIView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    gamecpUIView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1218601939:
                if (str.equals("updateAttribute")) {
                    gamecpUIView.updateAttribute(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    gamecpUIView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1438270457:
                if (str.equals("getRouteParams")) {
                    gamecpUIView.getRouteParams(callback);
                    return;
                }
                break;
            case 1776801896:
                if (str.equals("getReportTrackModel")) {
                    gamecpUIView.getReportTrackModel(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    gamecpUIView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    gamecpUIView.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
