package com.bytedance.android.gamecp.host_api.service;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import java.util.HashMap;

/* loaded from: classes35.dex */
public interface IHostContext extends IBaseHostService {
    String LIZ(Context context);

    void LJIIZILJ();

    String LJJIJL();

    HashMap<String, String> LJJJLZIJ();

    <T> T LJJLIIIJJIZ(ClientABTestKey<T> clientABTestKey, boolean z);

    boolean LJJLIIIJLLLLLLLZ();

    String LJJLIIJ(String str);

    void LJLILLLLZI();

    Context getAppContext();

    int getAppIcon();

    int getAppId();

    String getAppName();

    Application getApplication();

    String getChannel();

    String getDeviceId();

    String getDevicePlatform();

    long getVersionCode();

    int hostAppId();

    boolean isBoe();

    boolean isLocalTest();

    boolean isOpSandboxDevMode();
}
