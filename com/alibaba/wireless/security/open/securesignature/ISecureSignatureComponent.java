package com.alibaba.wireless.security.open.securesignature;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;

@InterfacePluginInfo(pluginName = "main")
/* loaded from: classes41.dex */
public interface ISecureSignatureComponent extends IComponent {
    String getSafeCookie(String str, String str2, String str3);

    String signRequest(SecurityGuardParamContext securityGuardParamContext, String str);
}
