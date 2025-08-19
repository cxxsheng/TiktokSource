package X;

import com.bytedance.mira.core.PluginClassLoader;

/* renamed from: X.0HsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458920HsN {
    public static ClassLoader LIZ(PluginClassLoader pluginClassLoader) {
        if (pluginClassLoader instanceof PluginClassLoader) {
            return pluginClassLoader.getInnerClassloader();
        }
        return pluginClassLoader;
    }
}
