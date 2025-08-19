package com.bytedance.android.ad.rewarded.spi;

import X.C19806812Ut;
import X.InterfaceC19585311dA;
import X.InterfaceC19807012Uv;
import X.InterfaceC21387518gA;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BDAServiceManager {
    public static final BDAServiceManager INSTANCE = new BDAServiceManager();
    public static final C19806812Ut INSTANCE$1 = new BaseSdkServiceManager() { // from class: X.12Ut
        @Override // com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager
        public final <T> void onCreateServiceByRefectionError(Class<T> cls, Throwable t2) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            Intrinsics.checkNotNullParameter(t2, "t");
            super.onCreateServiceByRefectionError(cls, t2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryCreateServiceByReflection error: clsName = ");
            sb.append(cls);
            RewardLogUtils.error(StringBuilderCache.release(sb), t2);
        }
    };
    public static boolean enableAdSdkRuntime;

    @JvmStatic
    public static /* synthetic */ void getEnableAdSdkRuntime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getINSTANCE$annotations() {
    }

    public static final boolean getEnableAdSdkRuntime() {
        return enableAdSdkRuntime;
    }

    @JvmStatic
    public static final void clear() {
        INSTANCE$1.clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.12Ut] */
    static {
        InterfaceC19585311dA settingsManager;
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        BDARSettingsModel settings = bDARSettingsManager.getSettings();
        boolean z = false;
        if (settings != null && settings.LJFF()) {
            z = true;
        }
        enableAdSdkRuntime = z;
        if (!z && (settingsManager = bDARSettingsManager.getSettingsManager()) != null) {
            settingsManager.LIZ(new InterfaceC21387518gA() { // from class: X.12L0
                @Override // X.InterfaceC21387518gA
                public final void onSettingsUpdateFail(int i, String str, Throwable th) {
                }

                @Override // X.InterfaceC21387518gA
                public final void onSettingsUpdateSuccess(JSONObject jSONObject) {
                    BDARSettingsModel settings2;
                    BDARSettingsManager bDARSettingsManager2 = BDARSettingsManager.INSTANCE;
                    InterfaceC19585311dA settingsManager2 = bDARSettingsManager2.getSettingsManager();
                    if (settingsManager2 != null) {
                        settingsManager2.LIZIZ(this);
                    }
                    boolean z2 = true;
                    if (!BDAServiceManager.getEnableAdSdkRuntime() && ((settings2 = bDARSettingsManager2.getSettings()) == null || !settings2.LJFF())) {
                        z2 = false;
                    }
                    BDAServiceManager.setEnableAdSdkRuntime(z2);
                }
            });
        }
    }

    public static final void setEnableAdSdkRuntime(boolean z) {
        enableAdSdkRuntime = z;
    }

    @JvmStatic
    public static final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) getService(cls, null);
    }

    @JvmStatic
    public static final <T> void unRegisterServiceFactory(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        INSTANCE$1.unRegisterServiceFactory(cls);
    }

    @JvmStatic
    public static final <T> void registerService(Class<T> cls, T t2) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        INSTANCE$1.registerService(cls, t2);
    }

    @JvmStatic
    public static final <T> void registerServiceFactory(Class<T> cls, InterfaceC19807012Uv<T> provider) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(provider, "provider");
        INSTANCE$1.registerServiceFactory(cls, provider);
    }

    @JvmStatic
    public static final <T> T getService(Class<T> cls, Object obj) {
        T t2;
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (enableAdSdkRuntime && (t2 = (T) BDASdkServiceManager.Companion.getService(cls, null)) != null) {
            return t2;
        }
        return (T) INSTANCE$1.getService(cls, obj);
    }
}
