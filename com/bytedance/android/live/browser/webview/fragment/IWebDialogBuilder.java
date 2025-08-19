package com.bytedance.android.live.browser.webview.fragment;

import X.C1486500og1;
import android.os.Parcelable;
import com.bytedance.android.live.browser.ICustomWebViewMonitor;

/* loaded from: classes25.dex */
public interface IWebDialogBuilder {
    BaseWebDialogFragment build();

    BaseWebDialogFragment build(Parcelable parcelable);

    IWebDialogBuilder setAbandonCoordinate(boolean z);

    IWebDialogBuilder setAutoShowNavBar(boolean z);

    IWebDialogBuilder setBackground(int i);

    IWebDialogBuilder setCanceledOnTouchOutside(boolean z);

    IWebDialogBuilder setCloseIconPosition(boolean z);

    IWebDialogBuilder setCloseType(int i);

    IWebDialogBuilder setCustomMonitor(ICustomWebViewMonitor iCustomWebViewMonitor);

    IWebDialogBuilder setEnableLynxBackground(boolean z);

    IWebDialogBuilder setEnablePullUp(boolean z);

    IWebDialogBuilder setEnableShare(boolean z);

    IWebDialogBuilder setFallbackSchema(String str);

    IWebDialogBuilder setFromLabel(String str);

    IWebDialogBuilder setGravity(int i);

    IWebDialogBuilder setHeight(int i);

    IWebDialogBuilder setHeightPercent(int i);

    IWebDialogBuilder setHidePoster(boolean z);

    IWebDialogBuilder setHorizontalHeight(int i);

    IWebDialogBuilder setHorizontalWidth(int i);

    IWebDialogBuilder setIndicatorColor(String str);

    IWebDialogBuilder setLandScapeCustomGravity(boolean z);

    IWebDialogBuilder setLandScapeCustomHeight(boolean z);

    IWebDialogBuilder setLandScapeCustomWidth(boolean z);

    IWebDialogBuilder setLynxCallback(C1486500og1 c1486500og1);

    IWebDialogBuilder setLynxThreadStrategy(int i);

    IWebDialogBuilder setMargin(int i);

    IWebDialogBuilder setMaskAlpha(float f);

    IWebDialogBuilder setMonitorPageService(String str);

    IWebDialogBuilder setNeedAnimation(boolean z);

    IWebDialogBuilder setOriginalScheme(String str);

    IWebDialogBuilder setPopUpType(String str);

    IWebDialogBuilder setPullDownClose(boolean z);

    IWebDialogBuilder setPullDownHeight(int i);

    IWebDialogBuilder setPullDownIndicatorNotShow(boolean z);

    IWebDialogBuilder setRadius(int i);

    IWebDialogBuilder setRadius(int i, int i2, int i3, int i4);

    IWebDialogBuilder setRateHeight(int i);

    IWebDialogBuilder setShowBack(boolean z);

    IWebDialogBuilder setShowClose(boolean z);

    IWebDialogBuilder setShowDim(boolean z);

    IWebDialogBuilder setUpCloseIconPosition(int i);

    IWebDialogBuilder setUpOffsetHeight(int i);

    IWebDialogBuilder setUpStatusBarBgColor(String str);

    IWebDialogBuilder setUpStatusBarColor(String str);

    IWebDialogBuilder setUrl(String str);

    IWebDialogBuilder setUseBottomClose(boolean z);

    IWebDialogBuilder setWidth(int i);

    IWebDialogBuilder setWidthPercent(int i);

    IWebDialogBuilder setWindowFloating(boolean z);
}
