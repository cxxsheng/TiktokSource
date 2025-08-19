package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import X.C0WAF;
import X.C0WAG;
import X.InterfaceC2270621DnN;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;

/* loaded from: classes14.dex */
public interface IHostPluginForDouyin extends IService {
    void check(Context context, PluginType pluginType, String str, InterfaceC2270621DnN interfaceC2270621DnN);

    void check(Context context, PluginType pluginType, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z);

    boolean checkPluginInstalled(String str);

    C0WAF createExoPlayerWrapper(Context context, C0WAG c0wag);

    boolean exoPlayerPluginReady();

    String getHostPackageName();

    String getNativeLibraryDir(String str);

    int getPluginAttributeMinVersion(String str);

    boolean isFull();

    boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader);

    Pair<Boolean, String> loadLibraryV2(int i, Context context, String str, String str2, ClassLoader classLoader);

    void preload(String str);
}
