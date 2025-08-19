package com.bytedance.android.livehostapi.foundation.depend;

import X.InterfaceC2270621DnN;
import android.content.Context;

/* loaded from: classes46.dex */
public interface IPluginType {
    void checkInstall(Context context, InterfaceC2270621DnN interfaceC2270621DnN);

    void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN);

    void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z);

    boolean checkLoaded();

    String getPackageName();

    String[] getPluginSoFiles();

    String getType();

    boolean isInstalled();

    boolean isNeedPreload();

    void load(Context context, boolean z);

    boolean load();

    void preload();
}
