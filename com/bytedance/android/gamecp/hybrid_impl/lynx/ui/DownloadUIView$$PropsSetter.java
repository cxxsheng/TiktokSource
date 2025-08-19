package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes35.dex */
public class DownloadUIView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        DownloadUIView downloadUIView = (DownloadUIView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1820950757:
                if (str.equals("use-cache-data")) {
                    downloadUIView.useCacheData(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -14626093:
                if (str.equals("download-info")) {
                    downloadUIView.setDownloadInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -14306478:
                if (str.equals("download-text")) {
                    downloadUIView.setDownloadText(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 512775608:
                if (str.equals("download-button-config")) {
                    downloadUIView.setDownloadButtonConfig(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2134824157:
                if (str.equals("download-ui-style")) {
                    downloadUIView.setDownloadUIStyle(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
