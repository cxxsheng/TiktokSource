package com.bytedance.android.livesdk.chatroom.brightness;

import X.C835540WjN;
import X.InterfaceC282230Av4;
import X.InterfaceC912590ZkM;
import Y.AObjectS158S0100000_20;
import android.app.Activity;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class LiveBrightnessService implements ILiveBrightnessService, InterfaceC282230Av4 {
    public static final C835540WjN Companion = new Object() { // from class: X.0WjN
    };
    public WeakReference<Activity> activityContext;
    public int adjustTimes;
    public LiveData<Map<String, String>> brightnessStrategy;
    public final Observer<Map<String, String>> brightnessStrategyObserver;
    public boolean forbid;
    public boolean haveChanged;
    public final Map<String, String> noStrategyMark;
    public int systemMaxBrightnessRawCache;

    private final float getMaxValue() {
        return 1.0f;
    }

    private final float getMinValue() {
        return 0.0f;
    }

    @Override // X.InterfaceC282200Av1
    public void onPropertyChange(Map<String, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public void reset() {
        this.adjustTimes = 0;
        this.activityContext = null;
        LiveData<Map<String, String>> liveData = this.brightnessStrategy;
        if (liveData != null) {
            liveData.removeObserver(this.brightnessStrategyObserver);
        }
        this.brightnessStrategy = null;
    }

    public LiveBrightnessService() {
        ServiceManager.registerService(ILiveBrightnessService.class, this);
        this.noStrategyMark = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("end", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("smooth", "false"));
        this.brightnessStrategyObserver = new AObjectS158S0100000_20(this, 5);
    }

    private final int getSystemMaxBrightnessRaw() throws Resources.NotFoundException {
        int integer;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        int i = this.systemMaxBrightnessRawCache;
        if (i > 0) {
            return i;
        }
        try {
            resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bri6.liv315", "gsysmaxbrira", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            integer = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            integer = 255;
        }
        this.systemMaxBrightnessRawCache = integer;
        return integer;
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public int getAutoBrightnessStatus() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
            return -1;
        }
        return ((Number) featureManager.getFeature("auto_brightness_enable", -1)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public int getEnvBrightnessValue() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
            return -1;
        }
        return ((Number) featureManager.getFeature("cur_environment_brightness", -1)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public int getSystemValue(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (int) (getBrightRate(activity) * 100);
    }

    @Override // X.InterfaceC282230Av4
    public boolean onLevelChange(int i) {
        if (i < 0) {
            this.forbid = true;
        } else {
            this.forbid = false;
        }
        return this.forbid;
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public void resetSystemBright(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
    }

    private final float getBrightRate(Activity activity) {
        float minValue;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            minValue = attributes.screenBrightness;
        } else {
            minValue = getMinValue();
        }
        if (minValue == -1.0f) {
            try {
                int i = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
                int systemMaxBrightnessRaw = getSystemMaxBrightnessRaw();
                if (Math.abs(i) > systemMaxBrightnessRaw) {
                    systemMaxBrightnessRaw = 1024;
                }
                minValue = i / systemMaxBrightnessRaw;
                return minValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bri6.liv315", "gbri5rat", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return minValue;
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public void setBright(Activity activity, float f) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = f;
            window.setAttributes(attributes);
        }
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public void autoBrightnessSet(Activity activity, boolean z) {
        LiveData<Map<String, String>> factor$default;
        if (activity != null && !z) {
            this.activityContext = new WeakReference<>(activity);
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService != null) {
                factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_auto_brightness", this.noStrategyMark, false, false, 12, null);
            } else {
                factor$default = null;
            }
            this.brightnessStrategy = factor$default;
            if (factor$default != null) {
                factor$default.observeForever(this.brightnessStrategyObserver);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService
    public Float adjustWindowBright(Activity activity, float f) {
        Window window;
        float f2 = -1.0f;
        if (this.forbid) {
            return Float.valueOf(-1.0f);
        }
        if (activity != null && (window = activity.getWindow()) != null) {
            float brightRate = getBrightRate(activity);
            WindowManager.LayoutParams attributes = window.getAttributes();
            float f3 = 0.0f;
            if (brightRate >= 0.0f && brightRate <= 1.0f) {
                if (f > 0.0f) {
                    f3 = ((1.0f - brightRate) * f) + brightRate;
                } else if (f < 0.0f) {
                    f3 = (f * brightRate) + brightRate;
                }
                attributes.screenBrightness = f3;
                window.setAttributes(attributes);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bright:");
                sb.append(brightRate);
                sb.append(",adjustBright:");
                sb.append(f3);
                ALogger.e("LiveBrightnessUtil", StringBuilderCache.release(sb));
                f2 = brightRate;
            }
            return Float.valueOf(f2);
        }
        return null;
    }
}
