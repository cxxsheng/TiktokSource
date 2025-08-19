package com.bytedance.android.live.browser;

import X.InterfaceC1416290mqm;
import android.os.Bundle;
import com.bytedance.android.annie.xbridge.mix.IExternalMethodInjector;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IH5AssistService extends IService {
    InterfaceC1416290mqm createSaaSDeprecatedBrowserFragment(Bundle bundle);

    BaseWebDialogFragment createWebDialogFragment();

    IExternalMethodInjector getExternalMethodInjector();

    Map<String, IDLXBridgeMethod> providerMethod(String str);

    Map<String, IDLXBridgeMethod> providerPreHandleMethod(String str);
}
