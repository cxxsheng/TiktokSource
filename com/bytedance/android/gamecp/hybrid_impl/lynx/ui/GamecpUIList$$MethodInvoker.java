package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class GamecpUIList$$MethodInvoker implements LynxUIMethodInvoker<GamecpUIList> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(GamecpUIList gamecpUIList, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -980170895:
                if (str.equals("scrollToPosition")) {
                    gamecpUIList.scrollToPosition(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    gamecpUIList.innerText(readableMap, callback);
                    return;
                }
                break;
            case -402165756:
                if (str.equals("scrollBy")) {
                    gamecpUIList.scrollBy(readableMap, callback);
                    return;
                }
                break;
            case -398364324:
                if (str.equals("autoScroll")) {
                    gamecpUIList.autoScroll(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    gamecpUIList.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -284097454:
                if (str.equals("initCache")) {
                    gamecpUIList.initCache();
                    return;
                }
                break;
            case -231782127:
                if (str.equals("getScrollInfo")) {
                    gamecpUIList.getScrollInfo(callback);
                    return;
                }
                break;
            case -142621742:
                if (str.equals("removeStickyView")) {
                    gamecpUIList.removeStickyView();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    gamecpUIList.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    gamecpUIList.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1363070069:
                if (str.equals("getVisibleCells")) {
                    gamecpUIList.getVisibleCells(callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    gamecpUIList.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    gamecpUIList.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    gamecpUIList.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
