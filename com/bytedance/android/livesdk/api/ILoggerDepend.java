package com.bytedance.android.livesdk.api;

import X.C17NH;
import java.util.Map;

/* loaded from: classes16.dex */
public interface ILoggerDepend {
    String getEventLiveType(C17NH c17nh);

    String getFuntionType();

    boolean isAlogOpt();

    String isDeviceTypePad();

    boolean isEnableSwitchLandscape();

    boolean isUIPhysicalLandscapeInResConfiguration();

    void putSjbUgcExtraRenderParams(String str, Map<String, String> map);
}
