package com.bytedance.android.live.browser.webview;

import android.os.Bundle;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;

/* loaded from: classes25.dex */
public interface IFullScreenWebPageBuilder {
    void jump();

    void jump(WebHybridParamVo webHybridParamVo, Bundle bundle);

    IFullScreenWebPageBuilder setDisableBounces(boolean z);

    IFullScreenWebPageBuilder setEnableShare(boolean z);

    IFullScreenWebPageBuilder setHideNavBar(boolean z);

    IFullScreenWebPageBuilder setHidePoster(boolean z);

    IFullScreenWebPageBuilder setHideStatusBar(boolean z);

    IFullScreenWebPageBuilder setIsOutUrlAndScene(boolean z, String str);

    IFullScreenWebPageBuilder setOriginalScheme(String str);

    IFullScreenWebPageBuilder setRequestCode(int i);

    IFullScreenWebPageBuilder setRotate(boolean z);

    IFullScreenWebPageBuilder setShowBack(boolean z);

    IFullScreenWebPageBuilder setShowProgress(boolean z);

    IFullScreenWebPageBuilder setStatusBarBgColor(String str);

    IFullScreenWebPageBuilder setStatusBarTextColor(String str);

    IFullScreenWebPageBuilder setSupportExchangeTheme(boolean z);

    IFullScreenWebPageBuilder setTitle(String str);

    IFullScreenWebPageBuilder setTransparentStatusBar(boolean z);

    IFullScreenWebPageBuilder setUseAnnie(boolean z);

    IFullScreenWebPageBuilder setUseAnnieXContainer(boolean z);
}
