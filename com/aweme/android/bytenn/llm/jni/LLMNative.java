package com.aweme.android.bytenn.llm.jni;

import X.C20031413Jd;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ugc.android.clientai.lang.model.engine.LangEngineCallback;
import com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LLMNative {
    public static boolean loadLibraryCalled;
    public static boolean loadLibrarySuccess;
    public static int loadLibraryTimes;
    public static final C20031413Jd Companion = new Object() { // from class: X.13Jd
    };
    public static final int maxLoadTimes = 5;
    public Map<String, String> promptCacheMap = MapsKt__MapsKt.emptyMap();
    public String engineHandleKey = "";

    public final native void nativeChatAsync(String str, Map<String, String> map, LangEngineCallback langEngineCallback);

    public final native String nativeGenerate(String str, Map<String, String> map, LangEnginePerfCallback langEnginePerfCallback);

    public final native void nativeGenerateAsync(String str, Map<String, String> map, LangEngineCallback langEngineCallback);

    public final native InitResult nativeLoad(Map<String, String> map, Map<String, String> map2);

    public final native int nativeRelease(String str);

    public final native int nativeResetChat(String str);

    public final native int nativeStop(String str);

    public final boolean isLibEnvReady() {
        return loadLibrarySuccess;
    }

    public final int nativeRelease() {
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            int iNativeRelease = nativeRelease(this.engineHandleKey);
            this.engineHandleKey = "";
            return iNativeRelease;
        }
        return -1;
    }

    public final int nativeResetChat() {
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            return nativeResetChat(this.engineHandleKey);
        }
        return -1;
    }

    public final int nativeStop() {
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            return nativeStop(this.engineHandleKey);
        }
        return -1;
    }

    public final boolean loadLibrary() {
        boolean z = loadLibrarySuccess;
        if (z || loadLibraryTimes >= maxLoadTimes) {
            return z;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytennllm");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytennllm-jni");
            loadLibrarySuccess = true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.aw.a.byt15.llm.jni.LLMNative", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.a.byt15.llm.jni.LLMNative", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
        loadLibraryTimes++;
        loadLibraryCalled = true;
        return loadLibrarySuccess;
    }

    public final void setPromptCache(Map<String, String> promptCacheMap) {
        Intrinsics.checkNotNullParameter(promptCacheMap, "promptCacheMap");
        this.promptCacheMap = promptCacheMap;
    }

    public final int nativeLoad(Map<String, String> params) {
        String handleKey;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!loadLibrarySuccess) {
            return -10;
        }
        if (this.engineHandleKey.length() > 0) {
            return 0;
        }
        InitResult initResultNativeLoad = nativeLoad(params, this.promptCacheMap);
        if (initResultNativeLoad == null || (handleKey = initResultNativeLoad.getHandleKey()) == null) {
            handleKey = "";
        }
        this.engineHandleKey = handleKey;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMNative.nativeLoad engineHandle:");
        sb.append(this.engineHandleKey);
        sb.append(" errCode:");
        if (initResultNativeLoad != null) {
            numValueOf = Integer.valueOf(initResultNativeLoad.getErrCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (initResultNativeLoad != null) {
            return initResultNativeLoad.getErrCode();
        }
        return -99;
    }

    public final String nativeGenerate(Map<String, String> params, LangEnginePerfCallback langEnginePerfCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            return nativeGenerate(this.engineHandleKey, params, langEnginePerfCallback);
        }
        return "?";
    }

    public final void nativeChatAsync(Map<String, String> params, LangEngineCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            nativeChatAsync(this.engineHandleKey, params, callback);
        } else {
            callback.onError("env not success or release");
        }
    }

    public final void nativeGenerateAsync(Map<String, String> params, LangEngineCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (loadLibrarySuccess && this.engineHandleKey.length() != 0) {
            nativeGenerateAsync(this.engineHandleKey, params, callback);
        } else {
            callback.onError("env not success or release");
        }
    }
}
