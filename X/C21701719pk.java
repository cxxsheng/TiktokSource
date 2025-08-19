package X;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebViewFactoryProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.ISdkToGlue;
import com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21701719pk implements ISdkToGlue {
    public static final Map<String, Method> LIZIZ = AbstractC21696819ox.LIZ(ISdkToGlue.class, "com.bytedance.webview.chromium.SdkToGlueImpl");
    public final Object LIZ;

    public C21701719pk() {
        try {
            this.LIZ = TTWebContext.getInstance().LIZIZ.LIZJ("com.bytedance.webview.chromium.SdkToGlueImpl", false).newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "<i", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("TT_WEBVIEW", "get SdkToGlue failure");
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void CreateBrowserUITaskExecutor() {
        Method method = (Method) ((HashMap) LIZIZ).get("CreateBrowserUITaskExecutor");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "CreateBrowserUITaskExecutor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "CreateBrowserUITaskExecutor invoke failure");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void cancelAllPreload() {
        Method method = (Method) ((HashMap) LIZIZ).get("cancelAllPreload");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "cancelAllPreload", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void clearAllPreloadCache() {
        Method method = (Method) ((HashMap) LIZIZ).get("clearAllPreloadCache");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "clearAllPreloadCache", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void clearPrerenderQueue() {
        Method method = (Method) ((HashMap) LIZIZ).get("clearPrerenderQueue");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "clearPrerenderQueue", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void ensureFactoryProviderCreated() {
        Method method = (Method) ((HashMap) LIZIZ).get("ensureFactoryProviderCreated");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "ensureFactoryProviderCreated", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "ensureFactoryProviderCreated invoke failure");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final Map<String, String> getCrashInfo() {
        Method method = (Method) ((HashMap) LIZIZ).get("getCrashInfo");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (Map) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getCrashInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return new HashMap();
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final String getDefaultUserAgentWithoutLoadWebView() {
        Method method = (Method) ((HashMap) LIZIZ).get("getDefaultUserAgentWithoutLoadWebView");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getDefaultUserAgentWithoutLoadWebView", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final String getLatestUrl() {
        Method method = (Method) ((HashMap) LIZIZ).get("getLatestUrl");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getLatestUrl", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final int getSccSafeBrowsingStyle() {
        Method method = (Method) ((HashMap) LIZIZ).get("getSccSafeBrowsingStyle");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getSccSafeBrowsingStyle", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final String getTTCookiePath() {
        Method method = (Method) ((HashMap) LIZIZ).get("getTTCookiePath");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getTTCookiePath", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "getTTCookiePath reflect error");
            }
        }
        return "";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final int getTTNetNativeInitErrorCode() {
        Method method = (Method) ((HashMap) LIZIZ).get("getTTNetNativeInitErrorCode");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getTTNetNativeInitErrorCode", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "getTTNetNativeInitErrorCode invoke failure");
        return -101;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final String getUserAgentString() {
        Method method = (Method) ((HashMap) LIZIZ).get("getUserAgentString");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getUserAgentString", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final long[] getV8PipeInterfaces() {
        Method method = (Method) ((HashMap) LIZIZ).get("getV8PipeInterfaces");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (long[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getV8PipeInterfaces", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final int getWebViewCount() {
        Method method = (Method) ((HashMap) LIZIZ).get("getWebViewCount");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getWebViewCount", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void initAwBrowserDependencies() {
        Method method = (Method) ((HashMap) LIZIZ).get("initAwBrowserDependencies");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "initAwBrowserDependencies", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "initAwBrowserDependencies invoke failure");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isAdblockEffective() {
        Method method = (Method) ((HashMap) LIZIZ).get("isAdblockEffective");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isAdblockEffective", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final boolean isAdblockEnable() {
        Method method = (Method) ((HashMap) LIZIZ).get("isAdblockEnable");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isAdblockEnable", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isDarkModeSupported() {
        Method method = (Method) ((HashMap) LIZIZ).get("isDarkModeSupported");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isDarkModeSupported", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isDarkStrategySupported() {
        Method method = (Method) ((HashMap) LIZIZ).get("isDarkStrategySupported");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isDarkStrategySupported", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isSupportAndroidX() {
        Method method = (Method) ((HashMap) LIZIZ).get("isSupportAndroidX");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isSupportAndroidX", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isTTwebviewAdblockAvailable() {
        if (this.LIZ == null) {
            return false;
        }
        Method method = (Method) ((HashMap) LIZIZ).get("isTTwebviewAdblockAvailable");
        if (method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isTTwebviewAdblockAvailable", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final void notifyAppInfoGetterAvailable() {
        Method method = (Method) ((HashMap) LIZIZ).get("notifyAppInfoGetterAvailable");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "notifyAppInfoGetterAvailable", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void pausePreload() {
        Method method = (Method) ((HashMap) LIZIZ).get("pausePreload");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "pausePreload", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void preInitAwBrowserAsync() {
        Method method = (Method) ((HashMap) LIZIZ).get("preInitAwBrowserAsync");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preInitAwBrowserAsync", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "preInitAwBrowserAsync invoke failure");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean preloadClasses() {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadClasses");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preloadClasses", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void resumePreload() {
        Method method = (Method) ((HashMap) LIZIZ).get("resumePreload");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "resumePreload", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean setUsingSysCookieEnable() {
        Method method = (Method) ((HashMap) LIZIZ).get("setUsingSysCookieEnable");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setUsingSysCookieEnable", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "setUsingSysCookieEnable error");
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean warmupRenderProcess() {
        Method method = (Method) ((HashMap) LIZIZ).get("warmupRenderProcess");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "warmupRenderProcess", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean launchRenderProcess() {
        Method method = (Method) ((HashMap) LIZIZ).get("launchRenderProcess");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "launchRenderProcess", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launchRenderProcess error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void addGlobalResourceEventListener(ISdkToGlueSdk113.IGlobalResourceEventListener iGlobalResourceEventListener) {
        addGlobalResourceEventListener((Object) iGlobalResourceEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void removeGlobalResourceEventListener(ISdkToGlueSdk113.IGlobalResourceEventListener iGlobalResourceEventListener) {
        removeGlobalResourceEventListener((Object) iGlobalResourceEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ISdkToGlueSdk112
    public final boolean CheckGlueVersion(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("CheckGlueVersion");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "CheckGlueVersion", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "CheckGlueVersion error");
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ISdkToGlueSdk112
    public final boolean CheckSdkVersion(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("CheckSdkVersion");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "CheckSdkVersion", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "CheckSdkVersion error");
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void addGlobalResourceEventListener(Object obj) {
        Method method = (Method) ((HashMap) LIZIZ).get("addGlobalResourceEventListener");
        Object obj2 = this.LIZ;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "addGlobalResourceEventListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void cancelPreload(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("cancelPreload");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "cancelPreload", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean checkSoRuntimeEnvironment(Context context) {
        Method method = (Method) ((HashMap) LIZIZ).get("checkSoRuntimeEnvironment");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{context})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "checkSoRuntimeEnvironment", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void clearPreloadCache(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("clearPreloadCache");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "clearPreloadCache", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final WebSettings getPrerenderSettings(Context context) {
        Method method = (Method) ((HashMap) LIZIZ).get("getPrerenderSettings");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (WebSettings) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{context});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getPrerenderSettings", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final WebViewFactoryProvider getProviderInstance(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("getProviderInstance");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return (WebViewFactoryProvider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "getProviderInstance", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "getProviderInstance error");
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isPrerenderExist(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("isPrerenderExist");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isPrerenderExist", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final void loadLibrary(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("loadLibrary");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "lolib", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ISdkToGlueSdk112
    public final void onCallMS(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("onCallMS");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "onCallMS", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void onSetSccEnable(boolean z) {
        Method method = (Method) ((HashMap) LIZIZ).get("onSetSccEnable");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "onSetSccEnable", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "onSetSccEnable reflect error");
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void preresolveHosts(String[] strArr) {
        Method method = (Method) ((HashMap) LIZIZ).get("preresolveHosts");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{strArr});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preresolveHosts", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void removeGlobalResourceEventListener(Object obj) {
        Method method = (Method) ((HashMap) LIZIZ).get("removeGlobalResourceEventListener");
        Object obj2 = this.LIZ;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "removeGlobalResourceEventListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void removePrerender(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("removePrerender");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "removePrerender", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final boolean setAdblockEnable(boolean z) {
        Method method = (Method) ((HashMap) LIZIZ).get("setAdblockEnable");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setAdblockEnable", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ISdkToGlueSdk112
    public final boolean setCustomedHeaders(Map<String, String> map) {
        Method method = (Method) ((HashMap) LIZIZ).get("setCustomedHeaders");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{map})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setCustomedHeaders", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final void setJsonObject(JSONObject jSONObject) {
        Method method = (Method) ((HashMap) LIZIZ).get("setJsonObject");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{jSONObject});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void trimMemory(int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("trimMemory");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Integer.valueOf(i)});
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "trimMemory", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C21704119q8.LIZIZ("TT_WEBVIEW", "trimMemory invoke failure");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void unregisterPiaManifest(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("unregisterPiaManifest");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "unregisterPiaManifest", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "unregisterPiaManifest reflect error");
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean removeResourcesByGroupId(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("removeResourcesByGroupId");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "removeResourcesByGroupId", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeResourcesByGroupId error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean setSysClassLoader(ClassLoader classLoader) {
        Method method = (Method) ((HashMap) LIZIZ).get("setSysClassLoader");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{classLoader})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setSysClassLoader", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSysClassLoader error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean enableFeature(String str, boolean z) {
        Method method = (Method) ((HashMap) LIZIZ).get("enableFeature");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Boolean.valueOf(z)})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "enableFeature", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean isFeatureSupport(String str, int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("isFeatureSupport");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "isFeatureSupport", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ISdkToGlueSdk112
    public final void preconnectUrl(String str, int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("preconnectUrl");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "pre17ur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void registerPiaManifest(String str, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("registerPiaManifest");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "registerPiaManifest", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "registerPiaManifest reflect error");
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final boolean setAdblockDeserializeFile(String str, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("setAdblockDeserializeFile");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, str2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setAdblockDeserializeFile", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final boolean setAdblockRulesPath(String[] strArr, String[] strArr2) {
        Method method = (Method) ((HashMap) LIZIZ).get("setAdblockRulesPath");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{strArr, strArr2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setAdblockRulesPath", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void setForceDark(WebSettings webSettings, int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("setForceDark");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{webSettings, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setForceDark", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void setForceDarkStrategy(WebSettings webSettings, int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("setForceDarkStrategy");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{webSettings, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setForceDarkStrategy", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.ISdkToGlueSdk111
    public final void setPreconnectUrl(String str, int i) {
        Method method = (Method) ((HashMap) LIZIZ).get("setPreconnectUrl");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setPreconnectUrl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean setRustRulesPath(String[] strArr, String[] strArr2) {
        Method method = (Method) ((HashMap) LIZIZ).get("setRustRulesPath");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{strArr, strArr2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setRustRulesPath", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void setSccSafeBrowsingStyle(int i, boolean z) {
        Method method = (Method) ((HashMap) LIZIZ).get("setSccSafeBrowsingStyle");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Integer.valueOf(i), Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "setSccSafeBrowsingStyle", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void requestDiskCache(String str, String str2, ISdkToGlueSdk113.RequestDiskCacheCallback requestDiskCacheCallback) {
        requestDiskCache(str, str2, (Object) requestDiskCacheCallback);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void onRequestAdblockRuleDone(String str, String str2, String str3) {
        Method method = (Method) ((HashMap) LIZIZ).get("onRequestAdblockRuleDone");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, str2, str3});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "onRequestAdblockRuleDone", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "onRequestAdblockRuleDone reflect error");
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void requestDiskCache(String str, String str2, Object obj) {
        Method method = (Method) ((HashMap) LIZIZ).get("requestDiskCache");
        Object obj2 = this.LIZ;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{str, str2, obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "requestDiskCache", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean preloadResource(String str, byte[] bArr, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadResource");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, bArr, str2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preres2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadResource error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean preloadResourceFromLocalPath(String str, Map<String, String> map, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadResourceFromLocalPath");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, map, str2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preloadResourceFromLocalPath", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadResourceFromLocalPath error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean preloadResourceFromNetwork(String str, String[] strArr, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadResourceFromNetwork");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, strArr, str2})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preloadResourceFromNetwork", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadResourceFromNetwork error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean preloadResourceFromByteArray(String str, String str2, byte[] bArr, String str3) {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadResourceFromByteArray");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, str2, bArr, str3})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preloadResourceFromByteArray", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadResourceFromByteArray error");
                sb.append(e.toString());
                C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final boolean prerenderUrl(String str, int i, int i2, WebSettings webSettings) {
        Method method = (Method) ((HashMap) LIZIZ).get("prerenderUrlOnUI");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2), webSettings})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "prerenderUrl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void preloadUrl(String str, long j, String str2, String str3, boolean z) {
        Method method = (Method) ((HashMap) LIZIZ).get("preloadUrl");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Long.valueOf(j), str2, str3, Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "preur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113
    public final void onUrlCheckDone(boolean z, int i, String str, long j, long j2, String str2) {
        Method method = (Method) ((HashMap) LIZIZ).get("onUrlCheckDone");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z), Integer.valueOf(i), str, Long.valueOf(j), Long.valueOf(j2), str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.SdkToGlueWrapper", "onUrlCheckDone", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("TT_WEBVIEW", "onUrlCheckDone reflect error");
            }
        }
    }
}
