package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.PluginDomains;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385681IKl {
    public static PluginDomains.PluginJSB LIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        String upperCase = method.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -2084521848:
                if (!upperCase.equals("DOWNLOAD")) {
                    return null;
                }
                return PluginDomains.PluginJSB.DOWNLOADFILE;
            case -1843719309:
                if (!upperCase.equals("SOCKET")) {
                    return null;
                }
                return PluginDomains.PluginJSB.SOCKET;
            case -1785265663:
                if (!upperCase.equals("UPLOAD")) {
                    return null;
                }
                return PluginDomains.PluginJSB.UPLOADFILE;
            case -868081148:
                if (!upperCase.equals("DOWNLOADFILE")) {
                    return null;
                }
                return PluginDomains.PluginJSB.DOWNLOADFILE;
            case 242550525:
                if (!upperCase.equals("UPLOADFILE")) {
                    return null;
                }
                return PluginDomains.PluginJSB.UPLOADFILE;
            case 1813675631:
                if (!upperCase.equals("REQUEST")) {
                    return null;
                }
                return PluginDomains.PluginJSB.REQUEST;
            case 1942407129:
                if (!upperCase.equals("WEBVIEW")) {
                    return null;
                }
                return PluginDomains.PluginJSB.WEBVIEW;
            default:
                return null;
        }
    }
}
