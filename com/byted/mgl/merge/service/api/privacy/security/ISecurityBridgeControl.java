package com.byted.mgl.merge.service.api.privacy.security;

import java.util.List;

/* loaded from: classes4.dex */
public interface ISecurityBridgeControl {

    public static final class DefaultImpls {
    }

    boolean controlBridgeInvoke(String str, String str2, String str3);

    List<String> getFreeBridgeList();

    List<String> getValidateBridgeList();

    void preMatchByAppId(String str, String str2);
}
