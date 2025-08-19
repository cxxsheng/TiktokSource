package com.byted.mgl.merge.dep.privacy.security;

import com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SecurityBridgeControlImpl implements ISecurityBridgeControl {
    public static final SecurityBridgeControlImpl INSTANCE = new SecurityBridgeControlImpl();
    public static List<String> jsbNames;

    @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
    public List<String> getFreeBridgeList() {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
    public List<String> getValidateBridgeList() {
        if (jsbNames == null) {
            jsbNames = CollectionsKt__CollectionsKt.arrayListOf("getLocation", "setClipboardData");
        }
        return jsbNames;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
    public void preMatchByAppId(String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.d("SecurityBridgeControl", "report appInfo to safe sdk for jsb control.");
    }

    @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
    public boolean controlBridgeInvoke(String appId, String bridgeName, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("control ");
        sb.append(bridgeName);
        sb.append(" invoke, path = ");
        sb.append(str);
        BdpLogger.d("SecurityBridgeControl", StringBuilderCache.release(sb));
        return false;
    }
}
