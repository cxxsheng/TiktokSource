package com.bytedance.android.livehostapi.foundation;

import X.C0WAF;
import X.C0WAG;
import X.InterfaceC2270621DnN;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.depend.IPluginType;

/* loaded from: classes46.dex */
public interface IHostPlugin extends IService {
    void check(Context context, IPluginType iPluginType, String str, InterfaceC2270621DnN interfaceC2270621DnN);

    void check(Context context, IPluginType iPluginType, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z);

    boolean checkPluginInstalled(String str);

    boolean checkPluginLoaded(String str);

    C0WAF createExoPlayerWrapper(Context context, C0WAG c0wag);

    boolean enableMiraClassLoaderOpt();

    boolean exoPlayerPluginReady();

    String getCameraPluginPackage();

    String getHostModeFilePath();

    String getHostPackageName();

    String getNativeLibraryDir(String str);

    <T> T getOrNull(Class<T> cls);

    int getPluginAttributeMinVersion(String str);

    boolean isFull();

    boolean load(String str);

    boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader);

    Pair<Boolean, String> loadLibraryV2(int i, Context context, String str, String str2, ClassLoader classLoader);

    void preload(String str);
}
