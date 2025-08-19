package com.byted.mgl.merge.local.pluginloader;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public final class Library {
    public static final Library INSTANCE = new Library();
    public static ISoLoader loader;

    public final ISoLoader getLoader() {
        return loader;
    }

    public final void setLoader(ISoLoader iSoLoader) {
        loader = iSoLoader;
    }

    public final void loadByName(String str) {
        String str2 = PluginLogger.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginLoader Library#loadByName(");
        sb.append(str);
        sb.append(')');
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        try {
            ISoLoader iSoLoader = loader;
            if (iSoLoader != null) {
                iSoLoader.loadByName(str);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            }
        } catch (Exception e) {
            String str3 = PluginLogger.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PluginLoader Library#loadByName(");
            sb2.append(str);
            sb2.append(") failed");
            BdpLogger.e(str3, StringBuilderCache.release(sb2));
            PluginLogger.logException(e);
        }
        BdpLogger.i(PluginLogger.TAG, "PluginLoader Library#loadByName(" + str + ") success");
    }

    public final void loadByPath(String str) {
        String str2 = PluginLogger.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginLoader Library#loadByPath(");
        sb.append(str);
        sb.append(')');
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        try {
            ISoLoader iSoLoader = loader;
            if (iSoLoader != null) {
                iSoLoader.loadByPath(str);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
            }
        } catch (Throwable th) {
            String str3 = PluginLogger.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PluginLoader Library#loadByPath(");
            sb2.append(str);
            sb2.append(") failed");
            BdpLogger.e(str3, StringBuilderCache.release(sb2));
            PluginLogger.logException(th);
        }
        BdpLogger.i(PluginLogger.TAG, "PluginLoader Library#loadByPath(" + str + ") success");
    }
}
