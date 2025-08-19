package com.bytedance.android.ec.sdk.plugin;

import X.C1033470ctK;
import X.C618390O7e;
import X.C618410O7g;
import X.InterfaceC618370O7c;
import android.app.Activity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PluginInitializer {
    public static final PluginInitializer INSTANCE = new PluginInitializer();

    public final boolean isInitialized() {
        Lazy<PluginLoader> lazy = PluginLoader.LJ;
        if (C618410O7g.LIZ().LIZ == 2) {
            return true;
        }
        return false;
    }

    public final void init(C1033470ctK c1033470ctK, Function1<? super Boolean, Unit> function1) {
        Lazy<PluginLoader> lazy = PluginLoader.LJ;
        if (C618410O7g.LIZ().LIZ == 2) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (function1 != null) {
            PluginLoader pluginLoaderLIZ = C618410O7g.LIZ();
            C618390O7e c618390O7e = new C618390O7e(function1);
            pluginLoaderLIZ.getClass();
            pluginLoaderLIZ.LIZJ.add(c618390O7e);
        }
        PluginLoader pluginLoaderLIZ2 = C618410O7g.LIZ();
        pluginLoaderLIZ2.LIZ();
        if (pluginLoaderLIZ2.LIZ == 2) {
            pluginLoaderLIZ2.LIZLLL();
            return;
        }
        InterfaceC618370O7c interfaceC618370O7cLJ = PluginLoader.LJ();
        if (interfaceC618370O7cLJ != null && interfaceC618370O7cLJ.isPluginInstalled()) {
            pluginLoaderLIZ2.LIZJ();
            return;
        }
        InterfaceC618370O7c interfaceC618370O7cLJ2 = PluginLoader.LJ();
        if (interfaceC618370O7cLJ2 == null) {
            return;
        }
        interfaceC618370O7cLJ2.downloadAndInstall(c1033470ctK);
    }

    public final void initWithProgress(Activity activity, C1033470ctK snapshot, Function1<? super Boolean, Unit> res) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(res, "res");
        Lazy<PluginLoader> lazy = PluginLoader.LJ;
        PluginLoader pluginLoaderLIZ = C618410O7g.LIZ();
        C618390O7e c618390O7e = new C618390O7e(res);
        pluginLoaderLIZ.getClass();
        pluginLoaderLIZ.LIZJ.add(c618390O7e);
        PluginLoader pluginLoaderLIZ2 = C618410O7g.LIZ();
        pluginLoaderLIZ2.getClass();
        snapshot.LJ = true;
        pluginLoaderLIZ2.LIZ();
        if (pluginLoaderLIZ2.LIZ == 2) {
            pluginLoaderLIZ2.LIZLLL();
            return;
        }
        InterfaceC618370O7c interfaceC618370O7cLJ = PluginLoader.LJ();
        if (interfaceC618370O7cLJ != null && interfaceC618370O7cLJ.isPluginInstalled()) {
            pluginLoaderLIZ2.LIZJ();
            return;
        }
        InterfaceC618370O7c interfaceC618370O7cLJ2 = PluginLoader.LJ();
        if (interfaceC618370O7cLJ2 == null) {
            return;
        }
        interfaceC618370O7cLJ2.downloadAndInstallImmediately(snapshot);
    }
}
